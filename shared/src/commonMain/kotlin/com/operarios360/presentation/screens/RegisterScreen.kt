package com.operarios360.presentation.screens

import com.operarios360.domain.model.RegisterRequest
import com.operarios360.domain.model.UserType
import com.operarios360.presentation.navigation.Navigator
import com.operarios360.presentation.navigation.Screen

/**
 * Pantalla de registro para nuevos usuarios
 */
class RegisterScreen(private val navigator: Navigator) {
    
    private var _state = RegisterState()
    val state: RegisterState get() = _state
    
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
     * Actualiza la confirmación de contraseña
     */
    fun onConfirmPasswordChange(confirmPassword: String) {
        _state = _state.copy(
            confirmPassword = confirmPassword,
            confirmPasswordError = if (confirmPassword.isBlank()) "Confirma tu contraseña" else null
        )
    }
    
    /**
     * Actualiza el nombre ingresado
     */
    fun onFirstNameChange(firstName: String) {
        _state = _state.copy(
            firstName = firstName,
            firstNameError = if (firstName.isBlank()) "El nombre es requerido" else null
        )
    }
    
    /**
     * Actualiza el apellido ingresado
     */
    fun onLastNameChange(lastName: String) {
        _state = _state.copy(
            lastName = lastName,
            lastNameError = if (lastName.isBlank()) "El apellido es requerido" else null
        )
    }
    
    /**
     * Actualiza el número de teléfono
     */
    fun onPhoneNumberChange(phoneNumber: String) {
        _state = _state.copy(phoneNumber = phoneNumber)
    }
    
    /**
     * Actualiza el tipo de usuario seleccionado
     */
    fun onUserTypeChange(userType: UserType) {
        _state = _state.copy(userType = userType)
    }
    
    /**
     * Actualiza el estado de aceptación de términos
     */
    fun onTermsAcceptedChange(accepted: Boolean) {
        _state = _state.copy(
            termsAccepted = accepted,
            termsError = if (!accepted) "Debes aceptar los términos y condiciones" else null
        )
    }
    
    /**
     * Intenta realizar el registro
     */
    fun onRegisterClick() {
        if (validateForm()) {
            _state = _state.copy(isLoading = true, generalError = null)
            
            val registerRequest = RegisterRequest(
                email = _state.email,
                password = _state.password,
                firstName = _state.firstName,
                lastName = _state.lastName,
                phoneNumber = _state.phoneNumber.takeIf { it.isNotBlank() },
                userType = _state.userType
            )
            
            // TODO: Implementar llamada al repositorio de autenticación
            performRegister(registerRequest)
        }
    }
    
    /**
     * Navega de vuelta al login
     */
    fun onBackToLoginClick() {
        navigator.navigateBack()
    }
    
    /**
     * Valida el formulario de registro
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
        
        if (_state.confirmPassword != _state.password) {
            _state = _state.copy(confirmPasswordError = "Las contraseñas no coinciden")
            isValid = false
        }
        
        if (_state.firstName.isBlank()) {
            _state = _state.copy(firstNameError = "El nombre es requerido")
            isValid = false
        }
        
        if (_state.lastName.isBlank()) {
            _state = _state.copy(lastNameError = "El apellido es requerido")
            isValid = false
        }
        
        if (!_state.termsAccepted) {
            _state = _state.copy(termsError = "Debes aceptar los términos y condiciones")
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
     * Realiza el registro del usuario
     */
    private fun performRegister(registerRequest: RegisterRequest) {
        // Simulación de registro exitoso
        // TODO: Implementar lógica real de registro
        try {
            // Simular delay de red
            Thread.sleep(2000)
            
            // Registro exitoso
            _state = _state.copy(isLoading = false)
            navigator.navigateAndClearStack(Screen.Home)
            
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                generalError = "Error al crear cuenta. Intenta nuevamente."
            )
        }
    }
    
    /**
     * Estado de la pantalla de registro
     */
    data class RegisterState(
        val email: String = "",
        val password: String = "",
        val confirmPassword: String = "",
        val firstName: String = "",
        val lastName: String = "",
        val phoneNumber: String = "",
        val userType: UserType = UserType.JOB_SEEKER,
        val termsAccepted: Boolean = false,
        val emailError: String? = null,
        val passwordError: String? = null,
        val confirmPasswordError: String? = null,
        val firstNameError: String? = null,
        val lastNameError: String? = null,
        val termsError: String? = null,
        val generalError: String? = null,
        val isLoading: Boolean = false,
        val isPasswordVisible: Boolean = false
    )
}
