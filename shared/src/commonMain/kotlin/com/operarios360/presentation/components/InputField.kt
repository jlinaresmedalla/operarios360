package com.operarios360.presentation.components

/**
 * Componente para campos de entrada de texto con validación
 */
class InputField {
    
    /**
     * Estado de un campo de entrada
     */
    data class InputFieldState(
        val value: String = "",
        val error: String? = null,
        val isEnabled: Boolean = true,
        val isRequired: Boolean = false,
        val isPassword: Boolean = false,
        val isPasswordVisible: Boolean = false,
        val placeholder: String = "",
        val label: String = ""
    )
    
    /**
     * Tipos de validación para campos
     */
    enum class ValidationType {
        EMAIL,
        PASSWORD,
        PHONE,
        TEXT,
        NONE
    }
    
    /**
     * Valida un campo de entrada según su tipo
     */
    fun validateField(value: String, type: ValidationType, isRequired: Boolean = false): String? {
        if (isRequired && value.isBlank()) {
            return "Este campo es requerido"
        }
        
        if (value.isBlank()) return null
        
        return when (type) {
            ValidationType.EMAIL -> validateEmail(value)
            ValidationType.PASSWORD -> validatePassword(value)
            ValidationType.PHONE -> validatePhone(value)
            ValidationType.TEXT -> validateText(value)
            ValidationType.NONE -> null
        }
    }
    
    /**
     * Valida formato de email
     */
    private fun validateEmail(email: String): String? {
        val emailRegex = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$"
        return if (email.matches(emailRegex.toRegex())) {
            null
        } else {
            "Formato de email inválido"
        }
    }
    
    /**
     * Valida contraseña
     */
    private fun validatePassword(password: String): String? {
        return when {
            password.length < 6 -> "La contraseña debe tener al menos 6 caracteres"
            !password.any { it.isDigit() } -> "La contraseña debe contener al menos un número"
            !password.any { it.isLetter() } -> "La contraseña debe contener al menos una letra"
            else -> null
        }
    }
    
    /**
     * Valida número de teléfono
     */
    private fun validatePhone(phone: String): String? {
        val phoneRegex = "^[+]?[0-9]{9,15}$"
        return if (phone.matches(phoneRegex.toRegex())) {
            null
        } else {
            "Número de teléfono inválido"
        }
    }
    
    /**
     * Valida texto general
     */
    private fun validateText(text: String): String? {
        return when {
            text.length < 2 -> "Debe tener al menos 2 caracteres"
            text.length > 100 -> "No puede exceder 100 caracteres"
            else -> null
        }
    }
}
