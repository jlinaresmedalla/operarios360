package com.operarios360.presentation.screens

import com.operarios360.presentation.navigation.Navigator
import com.operarios360.presentation.navigation.Screen

/**
 * Pantalla de splash que se muestra al iniciar la aplicación
 */
class SplashScreen(private val navigator: Navigator) {
    
    /**
     * Inicializa la pantalla de splash
     */
    fun initialize() {
        // Simular carga inicial de la aplicación
        checkAuthenticationStatus()
    }
    
    /**
     * Verifica el estado de autenticación del usuario
     */
    private fun checkAuthenticationStatus() {
        // TODO: Implementar verificación de token guardado
        // Por ahora, navegar directamente al login
        navigateToNextScreen(isUserLoggedIn = false)
    }
    
    /**
     * Navega a la siguiente pantalla basada en el estado de autenticación
     */
    private fun navigateToNextScreen(isUserLoggedIn: Boolean) {
        if (isUserLoggedIn) {
            navigator.navigateAndClearStack(Screen.Home)
        } else {
            navigator.navigateAndClearStack(Screen.Login)
        }
    }
    
    /**
     * Datos de la pantalla de splash
     */
    data class SplashState(
        val isLoading: Boolean = true,
        val appVersion: String = "1.0.0",
        val logoUrl: String? = null
    )
}
