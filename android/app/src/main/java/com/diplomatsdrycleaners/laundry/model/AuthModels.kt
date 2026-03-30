package com.diplomatsdrycleaners.laundry.model

enum class AuthMode {
    SIGN_IN,
    REGISTER
}

data class SessionUser(
    val fullName: String,
    val email: String,
    val role: UserRole,
    val phone: String? = null
)