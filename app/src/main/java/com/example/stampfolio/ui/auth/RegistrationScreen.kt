package com.example.stampfolio.ui.auth

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.ArrowDropDown
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.stampfolio.ui.components.PassportCoverContainer
import com.example.stampfolio.ui.components.VintageButton
import com.example.stampfolio.ui.components.VintageButtonStyle
import com.example.stampfolio.ui.components.VintageCard
import com.example.stampfolio.ui.components.VintageTextField
import com.example.stampfolio.ui.theme.EspressoText
import com.example.stampfolio.ui.theme.ParchmentCream
import com.example.stampfolio.ui.theme.StampfolioTheme

val CountryList = listOf(
    "Select Country of Origin",
    "United States",
    "United Kingdom",
    "Canada",
    "Australia",
    "France",
    "Germany",
    "Japan",
    "Switzerland",
    "Italy",
    "Spain",
    "Brazil",
    "India",
    "Mexico",
    "Netherlands",
    "Sweden",
    "Norway",
    "New Zealand",
    "Singapore",
    "South Korea",
    "Argentina"
)

@Composable
fun RegistrationScreen(
    viewModel: AuthViewModel,
    onNavigateToSignIn: () -> Unit,
    onRegistrationSuccess: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val regState = uiState as? AuthUiState.Registration ?: AuthUiState.Registration()

    var passwordVisible by remember { mutableStateOf(false) }
    var countryExpanded by remember { mutableStateOf(false) }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        BoxWithConstraints(
            modifier = Modifier.fillMaxSize()
        ) {
            val isWide = maxWidth >= 700.dp
            val scrollState = rememberScrollState()

            if (isWide) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                        .verticalScroll(scrollState)
                        .padding(24.dp),
                    horizontalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        PassportCoverContainer(
                            modifier = Modifier
                                .fillMaxWidth()
                                .fillMaxHeight(),
                            title = "Keepsake Passport",
                            subtitle = "Citizen Passport Application"
                        ) {
                            Text(
                                text = "Complete your credentials to request an official Keepsake Passport identity book and begin recording your global expeditions.",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontFamily = FontFamily.Serif
                                ),
                                color = ParchmentCream
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        VintageCard(
                            modifier = Modifier
                                .fillMaxWidth()
                                .fillMaxHeight(),
                            title = "Application Form"
                        ) {
                            RegistrationFormContent(
                                regState = regState,
                                passwordVisible = passwordVisible,
                                onPasswordVisibilityChanged = { passwordVisible = it },
                                countryExpanded = countryExpanded,
                                onCountryExpandedChanged = { countryExpanded = it },
                                viewModel = viewModel,
                                onNavigateToSignIn = onNavigateToSignIn,
                                onRegistrationSuccess = onRegistrationSuccess
                            )
                        }
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(WindowInsets.safeDrawing)
                        .padding(12.dp)
                ) {
                    PassportCoverContainer(
                        modifier = Modifier.fillMaxSize(),
                        title = "Keepsake Passport",
                        subtitle = "Citizen Passport Application"
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .verticalScroll(scrollState)
                                .padding(horizontal = 12.dp, vertical = 8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Text(
                                text = "Complete your credentials to request an official Keepsake Passport identity book.",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontFamily = FontFamily.Serif
                                ),
                                color = ParchmentCream,
                                textAlign = TextAlign.Center
                            )

                            Spacer(modifier = Modifier.height(12.dp))

                            RegistrationFormContent(
                                regState = regState,
                                passwordVisible = passwordVisible,
                                onPasswordVisibilityChanged = { passwordVisible = it },
                                countryExpanded = countryExpanded,
                                onCountryExpandedChanged = { countryExpanded = it },
                                viewModel = viewModel,
                                onNavigateToSignIn = onNavigateToSignIn,
                                onRegistrationSuccess = onRegistrationSuccess
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun RegistrationFormContent(
    regState: AuthUiState.Registration,
    passwordVisible: Boolean,
    onPasswordVisibilityChanged: (Boolean) -> Unit,
    countryExpanded: Boolean,
    onCountryExpandedChanged: (Boolean) -> Unit,
    viewModel: AuthViewModel,
    onNavigateToSignIn: () -> Unit,
    onRegistrationSuccess: (Long) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        // Full Name
        VintageTextField(
            value = regState.fullName,
            onValueChange = { viewModel.updateRegFullName(it) },
            label = "Full Name",
            placeholder = "e.g. Eleanor Vance",
            leadingIcon = Icons.Rounded.Person,
            isError = regState.fullNameError != null,
            singleLine = true
        )
        if (regState.fullNameError != null) {
            Text(
                text = regState.fullNameError!!,
                style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Serif),
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Username
        VintageTextField(
            value = regState.username,
            onValueChange = { viewModel.updateRegUsername(it) },
            label = "Unique Username",
            placeholder = "e.g. eleanor_v",
            leadingIcon = Icons.Rounded.AccountCircle,
            isError = regState.usernameError != null,
            singleLine = true
        )
        if (regState.usernameError != null) {
            Text(
                text = regState.usernameError!!,
                style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Serif),
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Email
        VintageTextField(
            value = regState.email,
            onValueChange = { viewModel.updateRegEmail(it) },
            label = "Email Address",
            placeholder = "e.g. eleanor@explorer.org",
            leadingIcon = Icons.Rounded.Email,
            isError = regState.emailError != null,
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
            singleLine = true
        )
        if (regState.emailError != null) {
            Text(
                text = regState.emailError!!,
                style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Serif),
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Password
        VintageTextField(
            value = regState.password,
            onValueChange = { viewModel.updateRegPassword(it) },
            label = "Secret Password",
            placeholder = "At least 6 characters",
            leadingIcon = Icons.Rounded.Lock,
            trailingIcon = {
                val image = if (passwordVisible) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility
                val description = if (passwordVisible) "Hide password" else "Show password"
                IconButton(onClick = { onPasswordVisibilityChanged(!passwordVisible) }) {
                    Icon(imageVector = image, contentDescription = description, tint = EspressoText)
                }
            },
            isError = regState.passwordError != null,
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true
        )
        if (regState.passwordError != null) {
            Text(
                text = regState.passwordError!!,
                style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Serif),
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
            )
        }

        Spacer(modifier = Modifier.height(12.dp))

        // Country of Origin Dropdown
        Box(modifier = Modifier.fillMaxWidth()) {
            VintageTextField(
                value = regState.countryOfOrigin,
                onValueChange = {},
                label = null,
                isError = regState.countryError != null,
                leadingIcon = Icons.Rounded.Public,
                trailingIcon = {
                    IconButton(onClick = { onCountryExpandedChanged(!countryExpanded) }) {
                        Icon(imageVector = Icons.Rounded.ArrowDropDown, contentDescription = "Select Country", tint = EspressoText)
                    }
                },
                singleLine = true
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .clickable { onCountryExpandedChanged(true) }
            ) {}

            DropdownMenu(
                expanded = countryExpanded,
                onDismissRequest = { onCountryExpandedChanged(false) },
                modifier = Modifier.fillMaxWidth(0.85f)
            ) {
                CountryList.forEach { country ->
                    DropdownMenuItem(
                        text = { Text(country, fontFamily = FontFamily.Serif) },
                        onClick = {
                            viewModel.updateRegCountry(country)
                            onCountryExpandedChanged(false)
                        }
                    )
                }
            }
        }
        if (regState.countryError != null) {
            Text(
                text = regState.countryError!!,
                style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Serif),
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(start = 4.dp, top = 2.dp)
            )
        }

        if (regState.generalError != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = regState.generalError!!,
                style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Serif),
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        VintageButton(
            onClick = {
                viewModel.registerUser(onSuccess = onRegistrationSuccess)
            },
            text = if (regState.isLoading) "Issuing Passport..." else "Issue Passport",
            enabled = !regState.isLoading,
            modifier = Modifier.fillMaxWidth(),
            style = VintageButtonStyle.BURGUNDY_EMBOSSED
        )

        Spacer(modifier = Modifier.height(16.dp))

        VintageButton(
            onClick = onNavigateToSignIn,
            text = "Already Registered? Sign In",
            modifier = Modifier.fillMaxWidth(),
            style = VintageButtonStyle.OUTLINE_PARCHMENT
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Preview(name = "Registration Screen Preview (Phone)", showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
fun RegistrationScreenPreview() {
    StampfolioTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            PassportCoverContainer(
                title = "Keepsake Passport",
                subtitle = "Citizen Passport Application"
            ) {
                Text(
                    text = "Complete your credentials to request an official Keepsake Passport identity book.",
                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif),
                    color = ParchmentCream,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(16.dp))
                VintageButton(
                    onClick = {},
                    text = "Issue Passport",
                    modifier = Modifier.fillMaxWidth(),
                    style = VintageButtonStyle.BURGUNDY_EMBOSSED
                )
            }
        }
    }
}
