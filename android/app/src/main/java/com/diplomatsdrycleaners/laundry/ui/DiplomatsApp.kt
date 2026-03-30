package com.diplomatsdrycleaners.laundry.ui

import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.ExperimentalLayoutApi
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.Assignment
import androidx.compose.material.icons.outlined.CleaningServices
import androidx.compose.material.icons.outlined.Email
import androidx.compose.material.icons.outlined.Inventory2
import androidx.compose.material.icons.outlined.LocalLaundryService
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.Logout
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.PeopleAlt
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Phone
import androidx.compose.material.icons.outlined.Reviews
import androidx.compose.material.icons.outlined.ShowChart
import androidx.compose.material.icons.outlined.Visibility
import androidx.compose.material.icons.outlined.VisibilityOff
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Divider
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.diplomatsdrycleaners.laundry.data.customerServices
import com.diplomatsdrycleaners.laundry.data.destinationsForRole
import com.diplomatsdrycleaners.laundry.data.metricsForRole
import com.diplomatsdrycleaners.laundry.data.onboardingSlides
import com.diplomatsdrycleaners.laundry.model.AuthMode
import com.diplomatsdrycleaners.laundry.model.DrawerDestination
import com.diplomatsdrycleaners.laundry.model.MetricCard
import com.diplomatsdrycleaners.laundry.model.ServiceCard
import com.diplomatsdrycleaners.laundry.model.SessionUser
import com.diplomatsdrycleaners.laundry.model.UserRole
import com.diplomatsdrycleaners.laundry.network.AuthApi
import com.diplomatsdrycleaners.laundry.network.AuthApiException
import com.diplomatsdrycleaners.laundry.ui.theme.BrassGold
import com.diplomatsdrycleaners.laundry.ui.theme.Cream
import com.diplomatsdrycleaners.laundry.ui.theme.ForestTeal
import com.diplomatsdrycleaners.laundry.ui.theme.InkBlue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@Composable
fun DiplomatsApp() {
    var onboardingComplete by remember { mutableStateOf(false) }
    var sessionUser by remember { mutableStateOf<SessionUser?>(null) }

    Surface(modifier = Modifier.fillMaxSize(), color = Cream) {
        when {
            !onboardingComplete -> OnboardingExperience(onContinue = { onboardingComplete = true })
            sessionUser == null -> AuthenticationExperience(onAuthenticated = { sessionUser = it })
            else -> DashboardShell(sessionUser = sessionUser!!, onLogout = { sessionUser = null })
        }
    }
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
private fun OnboardingExperience(onContinue: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { onboardingSlides.size })

    LaunchedEffect(Unit) {
        while (true) {
            delay(3200)
            val nextPage = (pagerState.currentPage + 1) % onboardingSlides.size
            pagerState.animateScrollToPage(nextPage)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.verticalGradient(
                    listOf(Color(0xFFF9F7F1), Color(0xFFECE2D0), Color(0xFFD9E5E1))
                )
            )
            .padding(24.dp),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(
                text = "Diplomats Drycleaners and Laundry",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = InkBlue
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = "Premium garment care, delivery coordination, and shop management in one mobile experience.",
                style = MaterialTheme.typography.bodyLarge,
                color = ForestTeal
            )
        }

        Column {
            HorizontalPager(state = pagerState) { page ->
                val slide = onboardingSlides[page]
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(420.dp),
                    shape = RoundedCornerShape(32.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.82f))
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(24.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(220.dp)
                                .clip(RoundedCornerShape(28.dp))
                                .background(
                                    Brush.linearGradient(
                                        listOf(Color(slide.accent), InkBlue, ForestTeal)
                                    )
                                )
                        ) {
                            Row(
                                modifier = Modifier
                                    .align(Alignment.Center)
                                    .padding(20.dp),
                                horizontalArrangement = Arrangement.spacedBy(18.dp)
                            ) {
                                DecorativeOrb(size = 92)
                                DecorativeOrb(size = 64)
                                DecorativeOrb(size = 118)
                            }
                        }
                        Column {
                            Text(
                                text = slide.title,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                color = InkBlue
                            )
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = slide.caption,
                                style = MaterialTheme.typography.bodyLarge,
                                color = ForestTeal
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(onboardingSlides.size) { index ->
                    val selected = index == pagerState.currentPage
                    Box(
                        modifier = Modifier
                            .height(10.dp)
                            .width(if (selected) 36.dp else 12.dp)
                            .clip(CircleShape)
                            .background(if (selected) BrassGold else InkBlue.copy(alpha = 0.2f))
                    )
                }
            }
        }

        TextButton(onClick = onContinue, modifier = Modifier.fillMaxWidth()) {
            Text(
                text = "Continue to sign in",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = InkBlue
            )
        }
    }
}

@Composable
private fun DecorativeOrb(size: Int) {
    Box(
        modifier = Modifier
            .size(size.dp)
            .clip(CircleShape)
            .background(Color.White.copy(alpha = 0.12f))
            .border(1.dp, Color.White.copy(alpha = 0.2f), CircleShape)
    )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun AuthenticationExperience(onAuthenticated: (SessionUser) -> Unit) {
    var authMode by remember { mutableStateOf(AuthMode.SIGN_IN) }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFF7F2E7), Color(0xFFE8F0EC), Color(0xFFFBF7EF))
                )
            ),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            Card(
                shape = RoundedCornerShape(30.dp),
                colors = CardDefaults.cardColors(containerColor = Color.Transparent)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Brush.linearGradient(listOf(InkBlue, ForestTeal, BrassGold)))
                        .padding(24.dp)
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "Welcome back to Diplomats Laundry",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                        Text(
                            text = "Customers can create accounts here. Admin and super admin accounts are created by the business owner and sign in with existing credentials.",
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color.White.copy(alpha = 0.88f)
                        )
                    }
                }
            }
        }

        item {
            FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                AuthMode.entries.forEach { mode ->
                    val selected = mode == authMode
                    Card(
                        modifier = Modifier.clickable { authMode = mode },
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (selected) InkBlue else Color.White.copy(alpha = 0.9f)
                        )
                    ) {
                        Text(
                            text = if (mode == AuthMode.SIGN_IN) "Sign in" else "Create customer account",
                            modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                            color = if (selected) Color.White else InkBlue,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }

        item {
            if (authMode == AuthMode.SIGN_IN) {
                SignInCard(onAuthenticated = onAuthenticated, onSwitchMode = { authMode = AuthMode.REGISTER })
            } else {
                RegisterCard(onAuthenticated = onAuthenticated, onSwitchMode = { authMode = AuthMode.SIGN_IN })
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SignInCard(
    onAuthenticated: (SessionUser) -> Unit,
    onSwitchMode: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    var selectedRole by remember { mutableStateOf(UserRole.CUSTOMER) }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isSubmitting by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.92f))
    ) {
        Column(
            modifier = Modifier.padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Sign in", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = InkBlue)
                Text("Choose the correct account role, then enter the email and password for that profile.", color = ForestTeal)
            }

            FlowRow(horizontalArrangement = Arrangement.spacedBy(10.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                UserRole.entries.forEach { role ->
                    val selected = role == selectedRole
                    Card(
                        modifier = Modifier.clickable { selectedRole = role },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = if (selected) BrassGold else Color(0xFFF6F2EA)
                        )
                    ) {
                        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
                            Text(role.title, color = InkBlue, fontWeight = FontWeight.Bold)
                            Text(role.subtitle, color = ForestTeal, style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }
            }

            AppTextField(
                value = email,
                onValueChange = {
                    email = it
                    errorMessage = null
                },
                label = "Email address",
                leadingIcon = Icons.Outlined.Email,
                keyboardType = KeyboardType.Email
            )

            PasswordField(
                value = password,
                onValueChange = {
                    password = it
                    errorMessage = null
                },
                label = "Password",
                passwordVisible = passwordVisible,
                onToggleVisibility = { passwordVisible = !passwordVisible }
            )

            if (errorMessage != null) {
                Text(text = errorMessage!!, color = Color(0xFF9F2D2D), style = MaterialTheme.typography.bodyMedium)
            }

            Button(
                onClick = {
                    val trimmedEmail = email.trim()
                    when {
                        trimmedEmail.isBlank() -> errorMessage = "Enter the email used for this account."
                        !trimmedEmail.contains("@") -> errorMessage = "Enter a valid email address."
                        password.length < 8 -> errorMessage = "Password must contain at least 8 characters."
                        else -> {
                            isSubmitting = true
                            coroutineScope.launch {
                                try {
                                    val authPayload = AuthApi.login(
                                        email = trimmedEmail,
                                        password = password,
                                        expectedRole = selectedRole
                                    )
                                    onAuthenticated(authPayload.user)
                                } catch (error: AuthApiException) {
                                    errorMessage = error.message
                                } catch (_: Exception) {
                                    errorMessage = "Unable to reach the server. Start the backend and verify the API base URL."
                                } finally {
                                    isSubmitting = false
                                }
                            }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isSubmitting,
                colors = ButtonDefaults.buttonColors(containerColor = InkBlue, contentColor = Color.White)
            ) {
                if (isSubmitting) {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = Color.White)
                } else {
                    Text("Sign in")
                }
            }

            TextButton(onClick = onSwitchMode, modifier = Modifier.fillMaxWidth(), enabled = !isSubmitting) {
                Text("Need a customer account? Register here.", color = ForestTeal)
            }
        }
    }
}

@Composable
private fun RegisterCard(
    onAuthenticated: (SessionUser) -> Unit,
    onSwitchMode: () -> Unit
) {
    val coroutineScope = rememberCoroutineScope()
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var isSubmitting by remember { mutableStateOf(false) }

    Card(
        shape = RoundedCornerShape(28.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.92f))
    ) {
        Column(
            modifier = Modifier.padding(22.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text("Create customer account", style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold, color = InkBlue)
                Text("Use your email address so the laundromat can send invoices and ready-for-pickup notifications.", color = ForestTeal)
            }

            AppTextField(
                value = fullName,
                onValueChange = {
                    fullName = it
                    errorMessage = null
                },
                label = "Full name",
                leadingIcon = Icons.Outlined.Person,
                keyboardType = KeyboardType.Text
            )

            AppTextField(
                value = email,
                onValueChange = {
                    email = it
                    errorMessage = null
                },
                label = "Email address",
                leadingIcon = Icons.Outlined.Email,
                keyboardType = KeyboardType.Email
            )

            AppTextField(
                value = phone,
                onValueChange = {
                    phone = it
                    errorMessage = null
                },
                label = "Phone number",
                leadingIcon = Icons.Outlined.Phone,
                keyboardType = KeyboardType.Phone
            )

            PasswordField(
                value = password,
                onValueChange = {
                    password = it
                    errorMessage = null
                },
                label = "Password",
                passwordVisible = passwordVisible,
                onToggleVisibility = { passwordVisible = !passwordVisible }
            )

            PasswordField(
                value = confirmPassword,
                onValueChange = {
                    confirmPassword = it
                    errorMessage = null
                },
                label = "Confirm password",
                passwordVisible = confirmPasswordVisible,
                onToggleVisibility = { confirmPasswordVisible = !confirmPasswordVisible }
            )

            if (errorMessage != null) {
                Text(text = errorMessage!!, color = Color(0xFF9F2D2D), style = MaterialTheme.typography.bodyMedium)
            }

            Button(
                onClick = {
                    val trimmedName = fullName.trim()
                    val trimmedEmail = email.trim()
                    val trimmedPhone = phone.trim()

                    when {
                        trimmedName.length < 3 -> errorMessage = "Enter your full name."
                        !trimmedEmail.contains("@") -> errorMessage = "Enter a valid email address."
                        trimmedPhone.length < 10 -> errorMessage = "Enter a valid phone number."
                        password.length < 8 -> errorMessage = "Password must contain at least 8 characters."
                        password != confirmPassword -> errorMessage = "Passwords do not match."
                        else -> {
                            isSubmitting = true
                            coroutineScope.launch {
                                try {
                                    val authPayload = AuthApi.registerCustomer(
                                        fullName = trimmedName,
                                        email = trimmedEmail,
                                        phone = trimmedPhone,
                                        password = password
                                    )
                                    onAuthenticated(authPayload.user)
                                } catch (error: AuthApiException) {
                                    errorMessage = error.message
                                } catch (_: Exception) {
                                    errorMessage = "Unable to reach the server. Start the backend and verify the API base URL."
                                } finally {
                                    isSubmitting = false
                                }
                            }
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                enabled = !isSubmitting,
                colors = ButtonDefaults.buttonColors(containerColor = BrassGold, contentColor = InkBlue)
            ) {
                if (isSubmitting) {
                    CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp, color = InkBlue)
                } else {
                    Text("Create account")
                }
            }

            TextButton(onClick = onSwitchMode, modifier = Modifier.fillMaxWidth(), enabled = !isSubmitting) {
                Text("Already have an account? Sign in.", color = ForestTeal)
            }
        }
    }
}

@Composable
private fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    leadingIcon: ImageVector,
    keyboardType: KeyboardType
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        label = { Text(label) },
        singleLine = true,
        leadingIcon = { Icon(leadingIcon, contentDescription = label) },
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType)
    )
}

@Composable
private fun PasswordField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    passwordVisible: Boolean,
    onToggleVisibility: () -> Unit
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(18.dp),
        label = { Text(label) },
        singleLine = true,
        leadingIcon = { Icon(Icons.Outlined.Lock, contentDescription = label) },
        trailingIcon = {
            IconButton(onClick = onToggleVisibility) {
                Icon(
                    imageVector = if (passwordVisible) Icons.Outlined.VisibilityOff else Icons.Outlined.Visibility,
                    contentDescription = if (passwordVisible) "Hide password" else "Show password"
                )
            }
        },
        visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password)
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun DashboardShell(
    sessionUser: SessionUser,
    onLogout: () -> Unit
) {
    val drawerState = rememberDrawerState(DrawerValue.Open)
    val destinations = destinationsForRole(sessionUser.role)
    var selectedDestinationIndex by remember(sessionUser.role) { mutableIntStateOf(0) }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "Diplomats Laundry",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.Bold,
                        color = InkBlue
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = sessionUser.role.subtitle,
                        style = MaterialTheme.typography.bodyMedium,
                        color = ForestTeal
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Card(
                        shape = RoundedCornerShape(22.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF4ECE0))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(sessionUser.fullName, color = InkBlue, fontWeight = FontWeight.Bold)
                            Text(sessionUser.email, color = ForestTeal, style = MaterialTheme.typography.bodyMedium)
                            if (!sessionUser.phone.isNullOrBlank()) {
                                Text(sessionUser.phone, color = ForestTeal, style = MaterialTheme.typography.bodySmall)
                            }
                        }
                    }
                }

                Divider(modifier = Modifier.padding(horizontal = 16.dp))

                destinations.forEachIndexed { index, destination ->
                    NavigationDrawerItem(
                        label = { Text(destination.label) },
                        selected = selectedDestinationIndex == index,
                        onClick = { selectedDestinationIndex = index },
                        icon = { Icon(iconForDestination(destination.label), contentDescription = destination.label) },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                    )
                }

                Spacer(modifier = Modifier.weight(1f))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp),
                    colors = CardDefaults.cardColors(containerColor = SandCardColor),
                    shape = RoundedCornerShape(24.dp)
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Text(
                            text = "Shop contacts",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = InkBlue
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text("0758953075", color = ForestTeal)
                        Text("0720871726", color = ForestTeal)
                        Text("diplomatsdrycleaners@gmail.com", color = ForestTeal)
                    }
                }

                TextButton(onClick = onLogout, modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                    Icon(Icons.Outlined.Logout, contentDescription = "Log out", tint = InkBlue)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Log out", color = InkBlue, fontWeight = FontWeight.Bold)
                }
            }
        }
    ) {
        Scaffold(containerColor = Color.Transparent) { paddingValues ->
            DashboardContent(
                sessionUser = sessionUser,
                selectedDestination = destinations[selectedDestinationIndex],
                paddingValues = paddingValues
            )
        }
    }
}

@Composable
private fun DashboardContent(
    sessionUser: SessionUser,
    selectedDestination: DrawerDestination,
    paddingValues: PaddingValues
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFFF7F3EA), Color(0xFFEAF0ED), Color(0xFFF5EEE2))
                )
            )
            .padding(paddingValues),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(18.dp)
    ) {
        item {
            HeroBanner(role = sessionUser.role)
        }

        item {
            AccountOverviewCard(sessionUser = sessionUser)
        }

        item {
            SectionHeader(
                title = selectedDestination.label,
                subtitle = selectedDestination.detail
            )
        }

        item {
            MetricRow(metrics = metricsForRole(sessionUser.role))
        }

        when (sessionUser.role) {
            UserRole.CUSTOMER -> {
                item {
                    ServiceShowcase(services = customerServices)
                }
                item {
                    OrderTimelineCard()
                }
            }

            UserRole.ADMIN -> {
                item {
                    AdminWorkboard()
                }
                item {
                    CommunicationCard(
                        title = "Invoice emails",
                        body = "Admins assess service charges after intake, send invoice emails, and notify customers when items are ready."
                    )
                }
            }

            UserRole.SUPER_ADMIN -> {
                item {
                    SuperAdminPanel()
                }
                item {
                    CommunicationCard(
                        title = "Operational visibility",
                        body = "Track revenue, review ratings, and maintain admin accounts without depending on manual summaries."
                    )
                }
            }
        }
    }
}

@Composable
private fun HeroBanner(role: UserRole) {
    Card(
        shape = RoundedCornerShape(30.dp),
        colors = CardDefaults.cardColors(containerColor = Color.Transparent)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Brush.linearGradient(
                        listOf(InkBlue, ForestTeal, BrassGold)
                    )
                )
                .padding(24.dp)
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = role.title,
                    style = MaterialTheme.typography.labelLarge,
                    color = Color.White.copy(alpha = 0.8f)
                )
                Text(
                    text = "Stylish laundry operations designed for delivery, invoicing, and trust.",
                    style = MaterialTheme.typography.headlineSmall,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Replace the current visual placeholders with your real onboarding photos and brand imagery later.",
                    style = MaterialTheme.typography.bodyLarge,
                    color = Color.White.copy(alpha = 0.86f)
                )
            }
        }
    }
}

@Composable
private fun AccountOverviewCard(sessionUser: SessionUser) {
    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))
    ) {
        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Signed in as ${sessionUser.fullName}", color = InkBlue, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            Text(sessionUser.email, color = ForestTeal, style = MaterialTheme.typography.bodyLarge)
            if (!sessionUser.phone.isNullOrBlank()) {
                Text(sessionUser.phone, color = ForestTeal, style = MaterialTheme.typography.bodyMedium)
            }
            Text(
                text = when (sessionUser.role) {
                    UserRole.CUSTOMER -> "Customers can book services, receive invoices by email, and monitor order progress."
                    UserRole.ADMIN -> "Admins can assess charges, update statuses, and send customer notifications."
                    UserRole.SUPER_ADMIN -> "Super admins manage staff access, ratings, reports, and shop performance."
                },
                color = ForestTeal,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}

@Composable
private fun SectionHeader(title: String, subtitle: String) {
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(text = title, style = MaterialTheme.typography.headlineSmall, color = InkBlue, fontWeight = FontWeight.Bold)
        Text(text = subtitle, style = MaterialTheme.typography.bodyLarge, color = ForestTeal)
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MetricRow(metrics: List<MetricCard>) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        metrics.forEach { metric ->
            Card(
                modifier = Modifier.width(160.dp),
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.88f))
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(text = metric.value, style = MaterialTheme.typography.headlineSmall, color = InkBlue, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(text = metric.label, style = MaterialTheme.typography.bodyMedium, color = ForestTeal)
                }
            }
        }
    }
}

@Composable
private fun ServiceShowcase(services: List<ServiceCard>) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(text = "Available services", style = MaterialTheme.typography.titleLarge, color = InkBlue, fontWeight = FontWeight.Bold)
        services.forEach { service ->
            Card(shape = RoundedCornerShape(22.dp), colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp),
                    horizontalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(Brush.linearGradient(listOf(BrassGold, ForestTeal)))
                    )
                    Column {
                        Text(text = service.title, color = InkBlue, fontWeight = FontWeight.Bold)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = service.caption, color = ForestTeal, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
        }
    }
}

@Composable
private fun OrderTimelineCard() {
    Card(shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFFEFBF4))) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Text("Customer flow", style = MaterialTheme.typography.titleLarge, color = InkBlue, fontWeight = FontWeight.Bold)
            TimelineRow("1", "Book service", "Customer selects dry cleaning, carpet cleaning, alterations, or special care.")
            TimelineRow("2", "Pickup arranged", "A laundromat collector visits the customer location and receives the items.")
            TimelineRow("3", "Invoice sent", "The shop assesses charges and emails item details, amount, and delivery timing.")
            TimelineRow("4", "Service complete", "Customer receives a ready notification with a direct app link for pickup status.")
        }
    }
}

@Composable
private fun AdminWorkboard() {
    Card(shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Admin operations", style = MaterialTheme.typography.titleLarge, color = InkBlue, fontWeight = FontWeight.Bold)
            Text("Handle intake, pricing, invoicing, and ready-for-pickup notifications from one control surface.", color = ForestTeal)
            WorkItem("Assess garments and household items", "Record item details and service category after collection reaches the shop.")
            WorkItem("Send invoice email", "Dispatch the customer invoice from the admin dashboard using Nodemailer in the backend.")
            WorkItem("Update service progress", "Move orders through picked up, invoiced, paid, cleaning, and ready states.")
        }
    }
}

@Composable
private fun SuperAdminPanel() {
    Card(shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = Color.White.copy(alpha = 0.9f))) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("Super admin authority", style = MaterialTheme.typography.titleLarge, color = InkBlue, fontWeight = FontWeight.Bold)
            WorkItem("Create and delete admins", "The business owner can provision staff accounts and remove them when necessary.")
            WorkItem("Read customer ratings", "View stars and comments to track service quality.")
            WorkItem("Review reports", "See total orders, pending work, customer volume, and accumulated revenue.")
        }
    }
}

@Composable
private fun CommunicationCard(title: String, body: String) {
    Card(shape = RoundedCornerShape(26.dp), colors = CardDefaults.cardColors(containerColor = Color(0xFFEEF3F1))) {
        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold, color = InkBlue)
            Text(body, style = MaterialTheme.typography.bodyLarge, color = ForestTeal)
        }
    }
}

@Composable
private fun TimelineRow(step: String, title: String, detail: String) {
    Row(horizontalArrangement = Arrangement.spacedBy(14.dp)) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .clip(CircleShape)
                .background(InkBlue),
            contentAlignment = Alignment.Center
        ) {
            Text(step, color = Color.White, fontWeight = FontWeight.Bold)
        }
        Column {
            Text(title, fontWeight = FontWeight.Bold, color = InkBlue)
            Text(detail, color = ForestTeal)
        }
    }
}

@Composable
private fun WorkItem(title: String, detail: String) {
    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
        Text(title, fontWeight = FontWeight.Bold, color = InkBlue)
        Text(detail, color = ForestTeal)
    }
}

private fun iconForDestination(label: String): ImageVector = when (label) {
    "Dashboard" -> Icons.Outlined.ShowChart
    "Services" -> Icons.Outlined.CleaningServices
    "My Orders" -> Icons.Outlined.Assignment
    "Payments" -> Icons.Outlined.Payments
    "Ratings" -> Icons.Outlined.Reviews
    "Orders Queue" -> Icons.Outlined.Inventory2
    "Invoices" -> Icons.Outlined.MailOutline
    "Delivery" -> Icons.Outlined.LocalLaundryService
    "Admin Accounts" -> Icons.Outlined.AdminPanelSettings
    "Customer Ratings" -> Icons.Outlined.Reviews
    "Reports" -> Icons.Outlined.PeopleAlt
    else -> Icons.Outlined.ShowChart
}

private val SandCardColor = Color(0xFFF1E7D6)
