package com.example.stampfolio.ui.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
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
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.window.core.layout.WindowSizeClass
import com.example.stampfolio.ui.components.PassportCoverContainer
import com.example.stampfolio.ui.components.VintageButton
import com.example.stampfolio.ui.components.VintageButtonStyle
import com.example.stampfolio.ui.components.VintageCard
import com.example.stampfolio.ui.components.VintageTextField
import com.example.stampfolio.ui.theme.EspressoText
import com.example.stampfolio.ui.theme.ParchmentCream
import com.example.stampfolio.ui.theme.StampfolioTheme

@Composable
fun SignInScreen(
    viewModel: AuthViewModel,
    onNavigateToRegistration: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val signInState = uiState as? AuthUiState.SignIn ?: AuthUiState.SignIn()

    SignInScreenContent(
        signInState = signInState,
        onUsernameOrEmailChange = viewModel::updateSignInUsernameOrEmail,
        onPasswordChange = viewModel::updateSignInPassword,
        onSignInClick = viewModel::signIn,
        onNavigateToRegistration = onNavigateToRegistration,
        modifier = modifier
    )
}

@Composable
private fun SignInScreenContent(
    signInState: AuthUiState.SignIn,
    onUsernameOrEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignInClick: () -> Unit,
    onNavigateToRegistration: () -> Unit,
    modifier: Modifier = Modifier
) {
    var passwordVisible by rememberSaveable { mutableStateOf(false) }

    val windowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val isWide = windowSizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND)
    val scrollState = rememberScrollState()

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        if (isWide) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .padding(32.dp),
                horizontalArrangement = Arrangement.spacedBy(32.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PassportCoverContainer(
                    modifier = Modifier.weight(1f),
                    title = "Keepsake Passport",
                    subtitle = "Port of Entry & Verification"
                ) {
                    Text(
                        text = "Please authenticate your travel credentials to inspect your passport registry across all territories and inspection points.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ParchmentCream,
                        textAlign = TextAlign.Center
                    )
                }

                VintageCard(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(scrollState),
                    title = "Traveler Verification"
                ) {
                    SignInFormContent(
                        signInState = signInState,
                        passwordVisible = passwordVisible,
                        onPasswordVisibilityChanged = { passwordVisible = it },
                        onUsernameOrEmailChange = onUsernameOrEmailChange,
                        onPasswordChange = onPasswordChange,
                        onSignInClick = onSignInClick,
                        onNavigateToRegistration = onNavigateToRegistration
                    )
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
                    subtitle = "Port of Entry & Verification"
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(scrollState)
                            .padding(horizontal = 4.dp, vertical = 4.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Please authenticate your travel credentials to inspect your passport registry.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ParchmentCream,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        SignInFormContent(
                            signInState = signInState,
                            passwordVisible = passwordVisible,
                            onPasswordVisibilityChanged = { passwordVisible = it },
                            onUsernameOrEmailChange = onUsernameOrEmailChange,
                            onPasswordChange = onPasswordChange,
                            onSignInClick = onSignInClick,
                            onNavigateToRegistration = onNavigateToRegistration
                        )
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
    onUsernameOrEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onSignInClick: () -> Unit,
    onNavigateToRegistration: () -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column(modifier = Modifier.fillMaxWidth()) {
        VintageTextField(
            value = signInState.usernameOrEmail,
            onValueChange = onUsernameOrEmailChange,
            label = "Username or Email",
            placeholder = "e.g. aurelius_traveler",
            leadingIcon = Icons.Rounded.Person,
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Down) }
            )
        )

        Spacer(modifier = Modifier.height(12.dp))

        VintageTextField(
            value = signInState.password,
            onValueChange = onPasswordChange,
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
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = {
                    focusManager.clearFocus()
                    onSignInClick()
                }
            )
        )

        signInState.errorMessage?.let { errorMessage ->
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        VintageButton(
            onClick = onSignInClick,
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

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Preview(name = "Sign-In Screen Preview (Phone)", showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
fun SignInScreenPreview() {
    StampfolioTheme {
        SignInScreenContent(
            signInState = AuthUiState.SignIn(usernameOrEmail = "aurelius_traveler"),
            onUsernameOrEmailChange = {},
            onPasswordChange = {},
            onSignInClick = {},
            onNavigateToRegistration = {}
        )
    }
}
