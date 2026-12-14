package com.example.stampfolio.ui.auth

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.runtime.NavKey
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.ui.NavDisplay
import kotlinx.serialization.Serializable

@Serializable
sealed interface AuthRoute : NavKey {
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
    val backStack = rememberNavBackStack(AuthRoute.SignIn)
    val lifecycleOwner = LocalLifecycleOwner.current

    LaunchedEffect(viewModel, lifecycleOwner) {
        lifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.events.collect { event ->
                when (event) {
                    is AuthEvent.NavigateToProfile -> {
                        backStack.clear()
                        backStack.add(AuthRoute.Profile(event.userId))
                    }
                }
            }
        }
    }

    NavDisplay(
        backStack = backStack,
        onBack = {
            if (backStack.size > 1) {
                backStack.removeLastOrNull()
                if (backStack.lastOrNull() is AuthRoute.SignIn) {
                    viewModel.navigateToSignIn()
                }
            }
        },
        modifier = modifier.fillMaxSize(),
        entryProvider = { key ->
            when (key) {
                is AuthRoute.SignIn -> NavEntry(key) {
                    SignInScreen(
                        viewModel = viewModel,
                        onNavigateToRegistration = {
                            viewModel.navigateToRegistration()
                            backStack.add(AuthRoute.Registration)
                        }
                    )
                }

                is AuthRoute.Registration -> NavEntry(key) {
                    RegistrationScreen(
                        viewModel = viewModel,
                        onNavigateToSignIn = {
                            viewModel.navigateToSignIn()
                            if (backStack.size > 1) {
                                backStack.removeLastOrNull()
                            } else {
                                backStack.clear()
                                backStack.add(AuthRoute.SignIn)
                            }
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

                else -> NavEntry(key) {}
            }
        }
    )
}
