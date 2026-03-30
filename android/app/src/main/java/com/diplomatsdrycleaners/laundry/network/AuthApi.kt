package com.diplomatsdrycleaners.laundry.network

import com.diplomatsdrycleaners.laundry.BuildConfig
import com.diplomatsdrycleaners.laundry.model.SessionUser
import com.diplomatsdrycleaners.laundry.model.UserRole
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

data class AuthPayload(
    val token: String,
    val user: SessionUser
)

class AuthApiException(message: String) : Exception(message)

object AuthApi {
    suspend fun login(email: String, password: String, expectedRole: UserRole): AuthPayload = withContext(Dispatchers.IO) {
        val response = post(
            path = "/auth/login",
            body = JSONObject()
                .put("email", email)
                .put("password", password)
        )

        val token = response.getString("token")
        val userResponse = get(path = "/auth/me", token = token)
        val user = userFromJson(userResponse)

        if (user.role != expectedRole) {
            throw AuthApiException("This account belongs to ${user.role.title}, not ${expectedRole.title}.")
        }

        AuthPayload(token = token, user = user)
    }

    suspend fun registerCustomer(
        fullName: String,
        email: String,
        phone: String,
        password: String
    ): AuthPayload = withContext(Dispatchers.IO) {
        val response = post(
            path = "/auth/register",
            body = JSONObject()
                .put("fullName", fullName)
                .put("email", email)
                .put("phone", phone)
                .put("password", password)
        )

        val token = response.getString("token")
        val userResponse = get(path = "/auth/me", token = token)
        AuthPayload(token = token, user = userFromJson(userResponse))
    }

    private fun userFromJson(json: JSONObject): SessionUser {
        return SessionUser(
            fullName = json.getString("fullName"),
            email = json.getString("email"),
            role = roleFromApi(json.getString("role")),
            phone = json.optString("phone").takeIf { it.isNotBlank() }
        )
    }

    private fun roleFromApi(role: String): UserRole = when (role) {
        "customer" -> UserRole.CUSTOMER
        "admin" -> UserRole.ADMIN
        "super_admin" -> UserRole.SUPER_ADMIN
        else -> throw AuthApiException("Unsupported role returned by server.")
    }

    private fun post(path: String, body: JSONObject): JSONObject {
        val connection = openConnection(path)
        connection.requestMethod = "POST"
        connection.doOutput = true
        connection.setRequestProperty("Content-Type", "application/json")

        OutputStreamWriter(connection.outputStream).use { writer ->
            writer.write(body.toString())
        }

        return parseResponse(connection)
    }

    private fun get(path: String, token: String): JSONObject {
        val connection = openConnection(path)
        connection.requestMethod = "GET"
        connection.setRequestProperty("Authorization", "Bearer $token")
        return parseResponse(connection)
    }

    private fun openConnection(path: String): HttpURLConnection {
        val url = URL(BuildConfig.API_BASE_URL + path)
        return (url.openConnection() as HttpURLConnection).apply {
            connectTimeout = 15_000
            readTimeout = 15_000
            setRequestProperty("Accept", "application/json")
        }
    }

    private fun parseResponse(connection: HttpURLConnection): JSONObject {
        val stream = if (connection.responseCode in 200..299) connection.inputStream else connection.errorStream
        val responseText = BufferedReader(InputStreamReader(stream)).use { reader ->
            reader.readText()
        }

        val json = responseText.takeIf { it.isNotBlank() }?.let(::JSONObject) ?: JSONObject()

        if (connection.responseCode !in 200..299) {
            throw AuthApiException(json.optString("message").ifBlank { "Request failed with code ${connection.responseCode}." })
        }

        return json
    }
}