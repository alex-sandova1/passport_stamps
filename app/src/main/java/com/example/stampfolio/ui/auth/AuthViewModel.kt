package com.example.stampfolio.ui.auth

import android.database.sqlite.SQLiteConstraintException
import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.stampfolio.domain.model.User
import com.example.stampfolio.domain.repository.UserRepository
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

sealed interface AuthEvent {
    data class NavigateToProfile(val userId: Long) : AuthEvent
}

sealed interface AuthUiState {
    data class SignIn(
        val usernameOrEmail: String = "",
        val password: String = "",
        val errorMessage: String? = null,
        val isLoading: Boolean = false
    ) : AuthUiState

    data class Registration(
        val fullName: String = "",
        val username: String = "",
        val email: String = "",
        val password: String = "",
        val countryOfOrigin: String = "",
        val fullNameError: String? = null,
        val usernameError: String? = null,
        val emailError: String? = null,
        val passwordError: String? = null,
        val countryError: String? = null,
        val generalError: String? = null,
        val isLoading: Boolean = false
    ) : AuthUiState

    data class Profile(
        val user: User
    ) : AuthUiState
}

class AuthViewModel(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow<AuthUiState>(AuthUiState.SignIn())
    val uiState: StateFlow<AuthUiState> = _uiState.asStateFlow()

    private val _events = Channel<AuthEvent>(Channel.BUFFERED)
    val events: Flow<AuthEvent> = _events.receiveAsFlow()

    fun navigateToSignIn() {
        _uiState.update { AuthUiState.SignIn() }
    }

    fun navigateToRegistration() {
        _uiState.update { AuthUiState.Registration() }
    }

    // Sign In state updates
    fun updateSignInUsernameOrEmail(value: String) {
        _uiState.update { state ->
            if (state is AuthUiState.SignIn) state.copy(usernameOrEmail = value, errorMessage = null) else state
        }
    }

    fun updateSignInPassword(value: String) {
        _uiState.update { state ->
            if (state is AuthUiState.SignIn) state.copy(password = value, errorMessage = null) else state
        }
    }

    fun signIn() {
        val currentState = _uiState.value as? AuthUiState.SignIn ?: return
        if (currentState.isLoading) return

        val usernameOrEmail = currentState.usernameOrEmail.trim()
        val password = currentState.password

        if (usernameOrEmail.isBlank() || password.isBlank()) {
            _uiState.update { state ->
                if (state is AuthUiState.SignIn) {
                    state.copy(errorMessage = "Please enter username/email and password.")
                } else {
                    state
                }
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { state ->
                if (state is AuthUiState.SignIn) state.copy(isLoading = true, errorMessage = null) else state
            }
            val result = userRepository.loginUser(usernameOrEmail, password)
            result.fold(
                onSuccess = { user ->
                    if (user != null) {
                        _uiState.update { AuthUiState.Profile(user) }
                        _events.send(AuthEvent.NavigateToProfile(user.id))
                    } else {
                        _uiState.update { state ->
                            if (state is AuthUiState.SignIn) {
                                state.copy(isLoading = false, errorMessage = "Invalid username/email or password.")
                            } else {
                                state
                            }
                        }
                    }
                },
                onFailure = {
                    _uiState.update { state ->
                        if (state is AuthUiState.SignIn) {
                            state.copy(isLoading = false, errorMessage = "Unable to authenticate right now. Please try again.")
                        } else {
                            state
                        }
                    }
                }
            )
        }
    }

    // Registration state updates
    fun updateRegFullName(value: String) {
        _uiState.update { state ->
            if (state is AuthUiState.Registration) {
                val error = if (value.isBlank()) "Full name cannot be empty" else null
                state.copy(fullName = value, fullNameError = error, generalError = null)
            } else {
                state
            }
        }
    }

    fun updateRegUsername(value: String) {
        val cleanValue = value.filterNot { it.isWhitespace() }
        _uiState.update { state ->
            if (state is AuthUiState.Registration) {
                val error = when {
                    cleanValue.isBlank() -> "Username cannot be empty"
                    cleanValue.length < 3 -> "Username must be at least 3 characters"
                    else -> null
                }
                state.copy(username = cleanValue, usernameError = error, generalError = null)
            } else {
                state
            }
        }
    }

    fun updateRegEmail(value: String) {
        _uiState.update { state ->
            if (state is AuthUiState.Registration) {
                val trimmed = value.trim()
                val error = when {
                    trimmed.isBlank() -> "Email cannot be empty"
                    !Patterns.EMAIL_ADDRESS.matcher(trimmed).matches() -> "Invalid email address format"
                    else -> null
                }
                state.copy(email = value, emailError = error, generalError = null)
            } else {
                state
            }
        }
    }

    fun updateRegPassword(value: String) {
        _uiState.update { state ->
            if (state is AuthUiState.Registration) {
                val error = when {
                    value.isBlank() -> "Password cannot be empty"
                    value.length < 6 -> "Password must be at least 6 characters"
                    else -> null
                }
                state.copy(password = value, passwordError = error, generalError = null)
            } else {
                state
            }
        }
    }

    fun updateRegCountry(value: String) {
        _uiState.update { state ->
            if (state is AuthUiState.Registration) {
                val error = if (value.isBlank()) "Please select a country of origin" else null
                state.copy(countryOfOrigin = value, countryError = error, generalError = null)
            } else {
                state
            }
        }
    }

    fun registerUser() {
        val currentState = _uiState.value as? AuthUiState.Registration ?: return
        if (currentState.isLoading) return

        val trimmedFullName = currentState.fullName.trim()
        val trimmedUsername = currentState.username.trim()
        val trimmedEmail = currentState.email.trim()
        val password = currentState.password
        val country = currentState.countryOfOrigin.trim()

        val fullNameErr = if (trimmedFullName.isBlank()) "Full name cannot be empty" else null
        val usernameErr = when {
            trimmedUsername.isBlank() -> "Username cannot be empty"
            trimmedUsername.length < 3 -> "Username must be at least 3 characters"
            else -> null
        }
        val emailErr = when {
            trimmedEmail.isBlank() -> "Email cannot be empty"
            !Patterns.EMAIL_ADDRESS.matcher(trimmedEmail).matches() -> "Invalid email address format"
            else -> null
        }
        val passwordErr = when {
            password.isBlank() -> "Password cannot be empty"
            password.length < 6 -> "Password must be at least 6 characters"
            else -> null
        }
        val countryErr = if (country.isBlank()) "Please select a country of origin" else null

        if (fullNameErr != null || usernameErr != null || emailErr != null || passwordErr != null || countryErr != null) {
            _uiState.update { state ->
                if (state is AuthUiState.Registration) {
                    state.copy(
                        fullNameError = fullNameErr,
                        usernameError = usernameErr,
                        emailError = emailErr,
                        passwordError = passwordErr,
                        countryError = countryErr
                    )
                } else {
                    state
                }
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { state ->
                if (state is AuthUiState.Registration) state.copy(isLoading = true, generalError = null) else state
            }

            if (userRepository.getUserByUsername(trimmedUsername) != null) {
                _uiState.update { state ->
                    if (state is AuthUiState.Registration) {
                        state.copy(isLoading = false, usernameError = "Username is already taken")
                    } else {
                        state
                    }
                }
                return@launch
            }

            if (userRepository.getUserByEmail(trimmedEmail) != null) {
                _uiState.update { state ->
                    if (state is AuthUiState.Registration) {
                        state.copy(isLoading = false, emailError = "Email is already registered")
                    } else {
                        state
                    }
                }
                return@launch
            }

            val newUser = User(
                fullName = trimmedFullName,
                username = trimmedUsername,
                email = trimmedEmail,
                password = password,
                countryOfOrigin = country
            )

            val result = userRepository.registerUser(newUser)
            result.fold(
                onSuccess = { id ->
                    val createdUser = newUser.copy(id = id, password = "")
                    _uiState.update { AuthUiState.Profile(createdUser) }
                    _events.send(AuthEvent.NavigateToProfile(id))
                },
                onFailure = { error ->
                    val message = if (error is SQLiteConstraintException) {
                        "An account with this username or email already exists."
                    } else {
                        "Registration failed. Please try again."
                    }
                    _uiState.update { state ->
                        if (state is AuthUiState.Registration) {
                            state.copy(isLoading = false, generalError = message)
                        } else {
                            state
                        }
                    }
                }
            )
        }
    }

    fun loadUserById(userId: Long) {
        viewModelScope.launch {
            val user = userRepository.getUserById(userId)
            if (user != null) {
                _uiState.update { AuthUiState.Profile(user) }
            }
        }
    }

    companion object {
        fun provideFactory(repository: UserRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
                        return AuthViewModel(repository) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
    }
}
