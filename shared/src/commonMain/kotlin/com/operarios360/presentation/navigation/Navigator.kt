package com.operarios360.presentation.navigation

/**
 * Clase que maneja la navegación entre pantallas
 */
class Navigator {
    private var _currentScreen: Screen = Screen.Splash
    private val navigationStack = mutableListOf<Screen>()
    
    val currentScreen: Screen
        get() = _currentScreen
    
    /**
     * Navega a una nueva pantalla
     */
    fun navigateTo(screen: Screen, addToBackStack: Boolean = true) {
        if (addToBackStack) {
            navigationStack.add(_currentScreen)
        }
        _currentScreen = screen
    }
    
    /**
     * Navega hacia atrás en el stack de navegación
     */
    fun navigateBack(): Boolean {
        return if (navigationStack.isNotEmpty()) {
            _currentScreen = navigationStack.removeLastOrNull() ?: Screen.Home
            true
        } else {
            false
        }
    }
    
    /**
     * Limpia el stack de navegación y navega a una pantalla específica
     */
    fun navigateAndClearStack(screen: Screen) {
        navigationStack.clear()
        _currentScreen = screen
    }
    
    /**
     * Reemplaza la pantalla actual sin agregar al stack
     */
    fun replace(screen: Screen) {
        _currentScreen = screen
    }
}
