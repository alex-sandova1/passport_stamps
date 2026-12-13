package com.example.stampfolio.ui.auth

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable
sealed interface AuthRoute {
    @Serializable
    data object SignIn : AuthRoute

    @Serializable
    data object Registration : AuthRoute

    @Serializable
    data class Profile(val userId: Long) : AuthRoute
}

@Composable
fun AuthNavigation(
    viewModel: AuthViewModel,
    modifier: Modifier = Modifier
) {
    val backStack = remember { mutableStateListOf<AuthRoute>(AuthRoute.SignIn) }

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
            }
        },
        modifier = modifier.fillMaxSize(),
        entryProvider = { key: AuthRoute ->
            when (key) {
                is AuthRoute.SignIn -> NavEntry(key) {
                    SignInScreen(
                        viewModel = viewModel,
                        onNavigateToRegistration = {
                            viewModel.navigateToRegistration()
                            backStack.add(AuthRoute.Registration)
                        },
                        onLoginSuccess = { userId ->
                            backStack.clear()
                            backStack.add(AuthRoute.Profile(userId))
                        }
                    )
                }

                is AuthRoute.Registration -> NavEntry(key) {
                    RegistrationScreen(
                        viewModel = viewModel,
                        onNavigateToSignIn = {
                            viewModel.navigateToSignIn()
                            backStack.removeLastOrNull()
                        },
                        onRegistrationSuccess = { userId ->
                            backStack.clear()
                            backStack.add(AuthRoute.Profile(userId))
                        }
                    )
                }

                is AuthRoute.Profile -> NavEntry(key) {
                    PassportProfileScreen(
                        userId = key.userId,
                        viewModel = viewModel,
                        onSignOut = {
                            viewModel.navigateToSignIn()
                            backStack.clear()
                            backStack.add(AuthRoute.SignIn)
                        }
                    )
                }
            }
        }
    )
}
