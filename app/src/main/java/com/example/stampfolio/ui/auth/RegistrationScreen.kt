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
import androidx.compose.material.icons.rounded.AccountCircle
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Public
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.adaptive.currentWindowAdaptiveInfoV2
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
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
import java.util.Locale

@Composable
fun RegistrationScreen(
    viewModel: AuthViewModel,
    onNavigateToSignIn: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val regState = uiState as? AuthUiState.Registration ?: AuthUiState.Registration()

    RegistrationScreenContent(
        regState = regState,
        onFullNameChange = viewModel::updateRegFullName,
        onUsernameChange = viewModel::updateRegUsername,
        onEmailChange = viewModel::updateRegEmail,
        onPasswordChange = viewModel::updateRegPassword,
        onCountrySelected = viewModel::updateRegCountry,
        onRegisterClick = viewModel::registerUser,
        onNavigateToSignIn = onNavigateToSignIn,
        modifier = modifier
    )
}

@Composable
private fun RegistrationScreenContent(
    regState: AuthUiState.Registration,
    onFullNameChange: (String) -> Unit,
    onUsernameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onCountrySelected: (String) -> Unit,
    onRegisterClick: () -> Unit,
    onNavigateToSignIn: () -> Unit,
    modifier: Modifier = Modifier
) {
    var passwordVisible by rememberSaveable { mutableStateOf(false) }
    var countryExpanded by rememberSaveable { mutableStateOf(false) }

    val windowSizeClass = currentWindowAdaptiveInfoV2().windowSizeClass
    val isWide = windowSizeClass.isWidthAtLeastBreakpoint(WindowSizeClass.WIDTH_DP_EXPANDED_LOWER_BOUND)
    val scrollState = rememberScrollState()

    val countries = remember {
        Locale.getISOCountries()
            .map { code -> Locale.Builder().setRegion(code).build().displayCountry }
            .filter { it.isNotBlank() }
            .distinct()
            .sorted()
    }

    Surface(
        modifier = modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background
    ) {
        if (isWide) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .windowInsetsPadding(WindowInsets.safeDrawing)
                    .padding(24.dp),
                horizontalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically
            ) {
                PassportCoverContainer(
                    modifier = Modifier.weight(1f),
                    title = "Keepsake Passport",
                    subtitle = "Citizen Passport Application"
                ) {
                    Text(
                        text = "Complete your credentials to request an official Keepsake Passport identity book and begin recording your global expeditions.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = ParchmentCream,
                        textAlign = TextAlign.Center
                    )
                }

                VintageCard(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(scrollState),
                    title = "Application Form"
                ) {
                    RegistrationFormContent(
                        regState = regState,
                        countries = countries,
                        passwordVisible = passwordVisible,
                        onPasswordVisibilityChanged = { passwordVisible = it },
                        countryExpanded = countryExpanded,
                        onCountryExpandedChanged = { countryExpanded = it },
                        onFullNameChange = onFullNameChange,
                        onUsernameChange = onUsernameChange,
                        onEmailChange = onEmailChange,
                        onPasswordChange = onPasswordChange,
                        onCountrySelected = onCountrySelected,
                        onRegisterClick = onRegisterClick,
                        onNavigateToSignIn = onNavigateToSignIn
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
                    subtitle = "Citizen Passport Application"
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
                            text = "Complete your credentials to request an official Keepsake Passport identity book.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = ParchmentCream,
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        RegistrationFormContent(
                            regState = regState,
                            countries = countries,
                            passwordVisible = passwordVisible,
                            onPasswordVisibilityChanged = { passwordVisible = it },
                            countryExpanded = countryExpanded,
                            onCountryExpandedChanged = { countryExpanded = it },
                            onFullNameChange = onFullNameChange,
                            onUsernameChange = onUsernameChange,
                            onEmailChange = onEmailChange,
                            onPasswordChange = onPasswordChange,
                            onCountrySelected = onCountrySelected,
                            onRegisterClick = onRegisterClick,
                            onNavigateToSignIn = onNavigateToSignIn
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RegistrationFormContent(
    regState: AuthUiState.Registration,
    countries: List<String>,
    passwordVisible: Boolean,
    onPasswordVisibilityChanged: (Boolean) -> Unit,
    countryExpanded: Boolean,
    onCountryExpandedChanged: (Boolean) -> Unit,
    onFullNameChange: (String) -> Unit,
    onUsernameChange: (String) -> Unit,
    onEmailChange: (String) -> Unit,
    onPasswordChange: (String) -> Unit,
    onCountrySelected: (String) -> Unit,
    onRegisterClick: () -> Unit,
    onNavigateToSignIn: () -> Unit
) {
    val focusManager = LocalFocusManager.current

    Column(modifier = Modifier.fillMaxWidth()) {
        VintageTextField(
            value = regState.fullName,
            onValueChange = onFullNameChange,
            label = "Full Name",
            placeholder = "e.g. Eleanor Vance",
            supportingText = regState.fullNameError,
            leadingIcon = Icons.Rounded.Person,
            isError = regState.fullNameError != null,
            keyboardOptions = KeyboardOptions(
                capitalization = KeyboardCapitalization.Words,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Down) }
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        VintageTextField(
            value = regState.username,
            onValueChange = onUsernameChange,
            label = "Unique Username",
            placeholder = "e.g. eleanor_v",
            supportingText = regState.usernameError,
            leadingIcon = Icons.Rounded.AccountCircle,
            isError = regState.usernameError != null,
            keyboardOptions = KeyboardOptions(
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Down) }
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        VintageTextField(
            value = regState.email,
            onValueChange = onEmailChange,
            label = "Email Address",
            placeholder = "e.g. eleanor@explorer.org",
            supportingText = regState.emailError,
            leadingIcon = Icons.Rounded.Email,
            isError = regState.emailError != null,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            ),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Down) }
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        VintageTextField(
            value = regState.password,
            onValueChange = onPasswordChange,
            label = "Secret Password",
            placeholder = "At least 6 characters",
            supportingText = regState.passwordError,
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
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            ),
            keyboardActions = KeyboardActions(
                onDone = { focusManager.clearFocus() }
            )
        )

        Spacer(modifier = Modifier.height(8.dp))

        ExposedDropdownMenuBox(
            expanded = countryExpanded,
            onExpandedChange = { onCountryExpandedChanged(it) },
            modifier = Modifier.fillMaxWidth()
        ) {
            VintageTextField(
                value = regState.countryOfOrigin,
                onValueChange = {},
                modifier = Modifier.menuAnchor(MenuAnchorType.PrimaryNotEditable),
                label = "Country of Origin",
                placeholder = "Select Country of Origin",
                supportingText = regState.countryError,
                readOnly = true,
                isError = regState.countryError != null,
                leadingIcon = Icons.Rounded.Public,
                trailingIcon = {
                    ExposedDropdownMenuDefaults.TrailingIcon(expanded = countryExpanded)
                }
            )

            ExposedDropdownMenu(
                expanded = countryExpanded,
                onDismissRequest = { onCountryExpandedChanged(false) }
            ) {
                countries.forEach { country ->
                    DropdownMenuItem(
                        text = { Text(country, style = MaterialTheme.typography.bodyMedium) },
                        onClick = {
                            onCountrySelected(country)
                            onCountryExpandedChanged(false)
                        },
                        contentPadding = ExposedDropdownMenuDefaults.ItemContentPadding
                    )
                }
            }
        }

        regState.generalError?.let { errorMessage ->
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = errorMessage,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.error
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        VintageButton(
            onClick = onRegisterClick,
            text = if (regState.isLoading) "Issuing Passport..." else "Issue Passport",
            enabled = !regState.isLoading,
            modifier = Modifier.fillMaxWidth(),
            style = VintageButtonStyle.BURGUNDY_EMBOSSED
        )

        Spacer(modifier = Modifier.height(14.dp))

        VintageButton(
            onClick = onNavigateToSignIn,
            text = "Already Registered? Sign In",
            modifier = Modifier.fillMaxWidth(),
            style = VintageButtonStyle.OUTLINE_PARCHMENT
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Preview(name = "Registration Screen Preview (Phone)", showBackground = true, device = "spec:width=411dp,height=891dp")
@Composable
fun RegistrationScreenPreview() {
    StampfolioTheme {
        RegistrationScreenContent(
            regState = AuthUiState.Registration(
                fullName = "Eleanor Vance",
                username = "eleanor_v",
                email = "eleanor@explorer.org",
                countryOfOrigin = "United States"
            ),
            onFullNameChange = {},
            onUsernameChange = {},
            onEmailChange = {},
            onPasswordChange = {},
            onCountrySelected = {},
            onRegisterClick = {},
            onNavigateToSignIn = {}
        )
    }
}
