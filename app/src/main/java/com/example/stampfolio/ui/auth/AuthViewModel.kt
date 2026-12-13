package com.example.stampfolio.ui.auth

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.stampfolio.domain.model.User
import com.example.stampfolio.domain.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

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
        val countryOfOrigin: String = "Select Country of Origin",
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

    fun signIn(onSuccess: (Long) -> Unit) {
        val currentState = _uiState.value
        if (currentState !is AuthUiState.SignIn) return

        val usernameOrEmail = currentState.usernameOrEmail.trim()
        val password = currentState.password

        if (usernameOrEmail.isBlank() || password.isBlank()) {
            _uiState.update { currentState.copy(errorMessage = "Please enter username/email and password.") }
            return
        }

        viewModelScope.launch {
            _uiState.update { currentState.copy(isLoading = true, errorMessage = null) }
            val result = userRepository.loginUser(usernameOrEmail, password)
            result.fold(
                onSuccess = { user ->
                    if (user != null) {
                        _uiState.update { AuthUiState.Profile(user) }
                        onSuccess(user.id)
                    } else {
                        _uiState.update { currentState.copy(isLoading = false, errorMessage = "Invalid username/email or password.") }
                    }
                },
                onFailure = { error ->
                    _uiState.update { currentState.copy(isLoading = false, errorMessage = error.localizedMessage ?: "Authentication failed.") }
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
            } else state
        }
    }

    fun updateRegUsername(value: String) {
        val cleanValue = value.filter { !it.isWhitespace() }
        _uiState.update { state ->
            if (state is AuthUiState.Registration) {
                val error = when {
                    cleanValue.isBlank() -> "Username cannot be empty"
                    cleanValue.length < 3 -> "Username must be at least 3 characters"
                    else -> null
                }
                state.copy(username = cleanValue, usernameError = error, generalError = null)
            } else state
        }
    }

    fun updateRegEmail(value: String) {
        _uiState.update { state ->
            if (state is AuthUiState.Registration) {
                val emailRegex = android.util.Patterns.EMAIL_ADDRESS
                val error = when {
                    value.isBlank() -> "Email cannot be empty"
                    !emailRegex.matcher(value).matches() -> "Invalid email address format"
                    else -> null
                }
                state.copy(email = value, emailError = error, generalError = null)
            } else state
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
            } else state
        }
    }

    fun updateRegCountry(value: String) {
        _uiState.update { state ->
            if (state is AuthUiState.Registration) {
                val error = if (value == "Select Country of Origin") "Please select a country of origin" else null
                state.copy(countryOfOrigin = value, countryError = error, generalError = null)
            } else state
        }
    }

    fun registerUser(onSuccess: (Long) -> Unit) {
        val currentState = _uiState.value
        if (currentState !is AuthUiState.Registration) return

        // Validate all fields
        val fullNameErr = if (currentState.fullName.isBlank()) "Full name cannot be empty" else null
        val usernameErr = when {
            currentState.username.isBlank() -> "Username cannot be empty"
            currentState.username.length < 3 -> "Username must be at least 3 characters"
            else -> null
        }
        val emailRegex = android.util.Patterns.EMAIL_ADDRESS
        val emailErr = when {
            currentState.email.isBlank() -> "Email cannot be empty"
            !emailRegex.matcher(currentState.email).matches() -> "Invalid email address format"
            else -> null
        }
        val passwordErr = when {
            currentState.password.isBlank() -> "Password cannot be empty"
            currentState.password.length < 6 -> "Password must be at least 6 characters"
            else -> null
        }
        val countryErr = if (currentState.countryOfOrigin == "Select Country of Origin" || currentState.countryOfOrigin.isBlank()) "Please select a country of origin" else null

        if (fullNameErr != null || usernameErr != null || emailErr != null || passwordErr != null || countryErr != null) {
            _uiState.update {
                currentState.copy(
                    fullNameError = fullNameErr,
                    usernameError = usernameErr,
                    emailError = emailErr,
                    passwordError = passwordErr,
                    countryError = countryErr
                )
            }
            return
        }

        viewModelScope.launch {
            _uiState.update { currentState.copy(isLoading = true, generalError = null) }

            // Check username uniqueness
            val existingUserByUsername = userRepository.getUserByUsername(currentState.username.trim())
            if (existingUserByUsername != null) {
                _uiState.update { currentState.copy(isLoading = false, usernameError = "Username is already taken") }
                return@launch
            }

            // Check email uniqueness
            val existingUserByEmail = userRepository.getUserByEmail(currentState.email.trim())
            if (existingUserByEmail != null) {
                _uiState.update { currentState.copy(isLoading = false, emailError = "Email is already registered") }
                return@launch
            }

            val newUser = User(
                fullName = currentState.fullName.trim(),
                username = currentState.username.trim(),
                email = currentState.email.trim(),
                password = currentState.password,
                countryOfOrigin = currentState.countryOfOrigin
            )

            val result = userRepository.registerUser(newUser)
            result.fold(
                onSuccess = { id ->
                    val createdUser = newUser.copy(id = id)
                    _uiState.update { AuthUiState.Profile(createdUser) }
                    onSuccess(id)
                },
                onFailure = { error ->
                    _uiState.update { currentState.copy(isLoading = false, generalError = error.localizedMessage ?: "Registration failed.") }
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
