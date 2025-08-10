package com.operarios360.presentation.screens

import com.operarios360.domain.model.LoginRequest
import com.operarios360.presentation.navigation.Navigator
import com.operarios360.presentation.navigation.Screen

/**
 * Pantalla de login para autenticación de usuarios
 */
class LoginScreen(private val navigator: Navigator) {
    
    private var _state = LoginState()
    val state: LoginState get() = _state
    
    /**
     * Actualiza el email ingresado
     */
    fun onEmailChange(email: String) {
        _state = _state.copy(
            email = email,
            emailError = if (email.isBlank()) "El email es requerido" else null
        )
    }
    
    /**
     * Actualiza la contraseña ingresada
     */
    fun onPasswordChange(password: String) {
        _state = _state.copy(
            password = password,
            passwordError = if (password.isBlank()) "La contraseña es requerida" else null
        )
    }
    
    /**
     * Intenta realizar el login
     */
    fun onLoginClick() {
        if (validateForm()) {
            _state = _state.copy(isLoading = true, generalError = null)
            
            val loginRequest = LoginRequest(
                email = _state.email,
                password = _state.password
            )
            
            // TODO: Implementar llamada al repositorio de autenticación
            performLogin(loginRequest)
        }
    }
    
    /**
     * Navega a la pantalla de registro
     */
    fun onRegisterClick() {
        navigator.navigateTo(Screen.Register)
    }
    
    /**
     * Navega a la pantalla de recuperación de contraseña
     */
    fun onForgotPasswordClick() {
        // TODO: Implementar pantalla de recuperación de contraseña
    }
    
    /**
     * Valida el formulario de login
     */
    private fun validateForm(): Boolean {
        var isValid = true
        
        if (_state.email.isBlank()) {
            _state = _state.copy(emailError = "El email es requerido")
            isValid = false
        } else if (!isValidEmail(_state.email)) {
            _state = _state.copy(emailError = "Email inválido")
            isValid = false
        }
        
        if (_state.password.isBlank()) {
            _state = _state.copy(passwordError = "La contraseña es requerida")
            isValid = false
        } else if (_state.password.length < 6) {
            _state = _state.copy(passwordError = "La contraseña debe tener al menos 6 caracteres")
            isValid = false
        }
        
        return isValid
    }
    
    /**
     * Valida formato de email
     */
    private fun isValidEmail(email: String): Boolean {
        return email.contains("@") && email.contains(".")
    }
    
    /**
     * Realiza el login del usuario
     */
    private fun performLogin(loginRequest: LoginRequest) {
        // Simulación de login exitoso
        // TODO: Implementar lógica real de autenticación
        try {
            // Simular delay de red
            Thread.sleep(2000)
            
            // Login exitoso
            _state = _state.copy(isLoading = false)
            navigator.navigateAndClearStack(Screen.Home)
            
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                generalError = "Error al iniciar sesión. Intenta nuevamente."
            )
        }
    }
    
    /**
     * Estado de la pantalla de login
     */
    data class LoginState(
        val email: String = "",
        val password: String = "",
        val emailError: String? = null,
        val passwordError: String? = null,
        val generalError: String? = null,
        val isLoading: Boolean = false,
        val isPasswordVisible: Boolean = false
    )
}
