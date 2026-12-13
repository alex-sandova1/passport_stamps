package com.example.stampfolio.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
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
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.stampfolio.ui.components.PassportCoverContainer
import com.example.stampfolio.ui.components.VintageButton
import com.example.stampfolio.ui.components.VintageButtonStyle
import com.example.stampfolio.ui.components.VintageCard
import com.example.stampfolio.ui.components.VintageTextField
import com.example.stampfolio.ui.theme.EspressoText
import com.example.stampfolio.ui.theme.StampfolioTheme

@Composable
fun SignInScreen(
    viewModel: AuthViewModel,
    onNavigateToRegistration: () -> Unit,
    onLoginSuccess: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val signInState = uiState as? AuthUiState.SignIn ?: AuthUiState.SignIn()

    var passwordVisible by remember { mutableStateOf(false) }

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
                        .verticalScroll(scrollState)
                        .padding(32.dp)
                        .navigationBarsPadding()
                        .padding(bottom = 64.dp),
                    horizontalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterHorizontally),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        PassportCoverContainer(
                            title = "Keepsake Passport",
                            subtitle = "Port of Entry & Verification"
                        ) {
                            Text(
                                text = "Please authenticate your travel credentials to inspect your passport registry across all territories and inspection points.",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontFamily = FontFamily.Serif
                                ),
                                color = EspressoText
                            )
                        }
                    }

                    Column(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        VintageCard(title = "Traveler Authentication") {
                            SignInFormContent(
                                signInState = signInState,
                                passwordVisible = passwordVisible,
                                onPasswordVisibilityChanged = { passwordVisible = it },
                                viewModel = viewModel,
                                onNavigateToRegistration = onNavigateToRegistration,
                                onLoginSuccess = onLoginSuccess
                            )
                        }
                    }
                }
            } else {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .verticalScroll(scrollState)
                        .padding(16.dp)
                        .navigationBarsPadding()
                        .padding(bottom = 64.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        PassportCoverContainer(
                            title = "Keepsake Passport",
                            subtitle = "Port of Entry & Verification"
                        ) {
                            Text(
                                text = "Please authenticate your travel credentials to inspect your passport registry.",
                                style = MaterialTheme.typography.bodyMedium.copy(
                                    fontFamily = FontFamily.Serif
                                ),
                                color = EspressoText
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            SignInFormContent(
                                signInState = signInState,
                                passwordVisible = passwordVisible,
                                onPasswordVisibilityChanged = { passwordVisible = it },
                                viewModel = viewModel,
                                onNavigateToRegistration = onNavigateToRegistration,
                                onLoginSuccess = onLoginSuccess
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SignInFormContent(
    signInState: AuthUiState.SignIn,
    passwordVisible: Boolean,
    onPasswordVisibilityChanged: (Boolean) -> Unit,
    viewModel: AuthViewModel,
    onNavigateToRegistration: () -> Unit,
    onLoginSuccess: (Long) -> Unit
) {
    Column(modifier = Modifier.fillMaxWidth()) {
        VintageTextField(
            value = signInState.usernameOrEmail,
            onValueChange = { viewModel.updateSignInUsernameOrEmail(it) },
            label = "Username or Email",
            placeholder = "e.g. aurelius_traveler",
            leadingIcon = Icons.Rounded.Person,
            singleLine = true
        )

        Spacer(modifier = Modifier.height(12.dp))

        VintageTextField(
            value = signInState.password,
            onValueChange = { viewModel.updateSignInPassword(it) },
            label = "Password",
            placeholder = "Enter your secret code",
            leadingIcon = Icons.Rounded.Lock,
            trailingIcon = {
                val image = if (passwordVisible) Icons.Rounded.VisibilityOff else Icons.Rounded.Visibility
                val description = if (passwordVisible) "Hide password" else "Show password"
                IconButton(onClick = { onPasswordVisibilityChanged(!passwordVisible) }) {
                    Icon(imageVector = image, contentDescription = description, tint = EspressoText)
                }
            },
            visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
            singleLine = true
        )

        if (signInState.errorMessage != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = signInState.errorMessage!!,
                style = MaterialTheme.typography.bodySmall.copy(fontFamily = FontFamily.Serif),
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        VintageButton(
            onClick = {
                viewModel.signIn(onSuccess = onLoginSuccess)
            },
            text = if (signInState.isLoading) "Authenticating..." else "Present Passport",
            enabled = !signInState.isLoading,
            modifier = Modifier.fillMaxWidth(),
            style = VintageButtonStyle.BURGUNDY_EMBOSSED
        )

        Spacer(modifier = Modifier.height(16.dp))

        VintageButton(
            onClick = onNavigateToRegistration,
            text = "New Traveler? Register",
            modifier = Modifier.fillMaxWidth(),
            style = VintageButtonStyle.OUTLINE_PARCHMENT
        )

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Preview(name = "Sign-In Screen Preview (Phone)", showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
fun SignInScreenPreview() {
    StampfolioTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                PassportCoverContainer(
                    title = "Keepsake Passport",
                    subtitle = "Port of Entry & Verification"
                ) {
                    Text(
                        text = "Please authenticate your travel credentials to inspect your passport registry.",
                        style = MaterialTheme.typography.bodyMedium.copy(fontFamily = FontFamily.Serif),
                        color = EspressoText
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    VintageButton(
                        onClick = {},
                        text = "Present Passport",
                        modifier = Modifier.fillMaxWidth(),
                        style = VintageButtonStyle.BURGUNDY_EMBOSSED
                    )
                }
            }
        }
    }
}
