package com.operarios360.presentation

import com.operarios360.presentation.navigation.Navigator
import com.operarios360.presentation.navigation.Screen
import com.operarios360.presentation.screens.*
import com.operarios360.presentation.components.NotificationManager

/**
 * Controlador principal de la aplicación que maneja la navegación y las pantallas
 */
class AppController {
    
    private val navigator = Navigator()
    private val notificationManager = NotificationManager()
    
    // Pantallas de la aplicación
    private val splashScreen = SplashScreen(navigator)
    private val loginScreen = LoginScreen(navigator)
    private val registerScreen = RegisterScreen(navigator)
    private val homeScreen = HomeScreen(navigator)
    private val searchScreen = SearchScreen(navigator)
    private val profileScreen = ProfileScreen(navigator)
    private val favoritesScreen = FavoritesScreen(navigator)
    private val applicationsScreen = ApplicationsScreen(navigator)
    
    // Cache de pantallas de detalle de trabajo (por ID)
    private val jobDetailScreens = mutableMapOf<String, JobDetailScreen>()
    
    /**
     * Inicializa la aplicación
     */
    fun initialize() {
        navigator.navigateAndClearStack(Screen.Splash)
        splashScreen.initialize()
        
        // Mostrar notificación de bienvenida
        notificationManager.showInfo(
            "Bienvenido a Operarios 360",
            "Encuentra tu próximo trabajo aquí"
        )
    }
    
    /**
     * Obtiene la pantalla actual
     */
    fun getCurrentScreen(): Screen {
        return navigator.currentScreen
    }
    
    /**
     * Obtiene el administrador de notificaciones
     */
    fun getNotificationManager(): NotificationManager = notificationManager
    
    /**
     * Obtiene la instancia de la pantalla de splash
     */
    fun getSplashScreen(): SplashScreen = splashScreen
    
    /**
     * Obtiene la instancia de la pantalla de login
     */
    fun getLoginScreen(): LoginScreen = loginScreen
    
    /**
     * Obtiene la instancia de la pantalla de registro
     */
    fun getRegisterScreen(): RegisterScreen = registerScreen
    
    /**
     * Obtiene la instancia de la pantalla home
     */
    fun getHomeScreen(): HomeScreen {
        // Inicializar si es la primera vez que se accede
        if (!homeScreen.state.jobs.any()) {
            homeScreen.initialize()
        }
        return homeScreen
    }
    
    /**
     * Obtiene la instancia de la pantalla de búsqueda
     */
    fun getSearchScreen(): SearchScreen {
        if (!searchScreen.state.recentSearches.any()) {
            searchScreen.initialize()
        }
        return searchScreen
    }
    
    /**
     * Obtiene la instancia de la pantalla de perfil
     */
    fun getProfileScreen(): ProfileScreen {
        if (profileScreen.state.user == null) {
            profileScreen.initialize()
        }
        return profileScreen
    }
    
    /**
     * Obtiene la instancia de la pantalla de favoritos
     */
    fun getFavoritesScreen(): FavoritesScreen {
        if (!favoritesScreen.state.favoriteJobs.any()) {
            favoritesScreen.initialize()
        }
        return favoritesScreen
    }
    
    /**
     * Obtiene la instancia de la pantalla de aplicaciones
     */
    fun getApplicationsScreen(): ApplicationsScreen {
        if (!applicationsScreen.state.applications.any()) {
            applicationsScreen.initialize()
        }
        return applicationsScreen
    }
    
    /**
     * Obtiene o crea una pantalla de detalle de trabajo
     */
    fun getJobDetailScreen(jobId: String): JobDetailScreen {
        return jobDetailScreens.getOrPut(jobId) {
            JobDetailScreen(navigator, jobId).also {
                it.initialize()
            }
        }
    }
    
    /**
     * Maneja el botón de retroceso del sistema
     */
    fun onBackPressed(): Boolean {
        return when (navigator.currentScreen) {
            Screen.Splash -> false // No permitir retroceso desde splash
            Screen.Login -> false // No permitir retroceso desde login (es la pantalla base)
            Screen.Home -> false // No permitir retroceso desde home (es la pantalla principal)
            else -> navigator.navigateBack()
        }
    }
    
    /**
     * Cierra sesión del usuario
     */
    fun logout() {
        // Limpiar cache de pantallas
        jobDetailScreens.clear()
        
        // Mostrar notificación de cierre de sesión
        notificationManager.showInfo(
            "Sesión cerrada",
            "Has cerrado sesión exitosamente"
        )
        
        // TODO: Limpiar datos de sesión, tokens, etc.
        navigator.navigateAndClearStack(Screen.Login)
    }
    
    /**
     * Navega a una pantalla específica
     */
    fun navigateTo(screen: Screen) {
        navigator.navigateTo(screen)
        
        // Inicializar pantalla si es necesario
        when (screen) {
            Screen.Search -> {
                if (!searchScreen.state.recentSearches.any()) {
                    searchScreen.initialize()
                }
            }
            Screen.Profile -> {
                if (profileScreen.state.user == null) {
                    profileScreen.initialize()
                }
            }
            Screen.Favorites -> {
                if (!favoritesScreen.state.favoriteJobs.any()) {
                    favoritesScreen.initialize()
                }
            }
            Screen.Applications -> {
                if (!applicationsScreen.state.applications.any()) {
                    applicationsScreen.initialize()
                }
            }
            else -> { /* No action needed */ }
        }
    }
    
    /**
     * Navega al detalle de un trabajo específico
     */
    fun navigateToJobDetail(jobId: String) {
        navigateTo(Screen.JobDetail.createRoute(jobId))
    }
    
    /**
     * Refresca los datos de la pantalla actual
     */
    fun refreshCurrentScreen() {
        when (navigator.currentScreen) {
            Screen.Home -> homeScreen.onRefresh()
            Screen.Search -> searchScreen.initialize()
            Screen.Profile -> profileScreen.initialize()
            Screen.Favorites -> favoritesScreen.onRefresh()
            Screen.Applications -> applicationsScreen.onRefresh()
            else -> { /* No refresh needed */ }
        }
    }
    
    /**
     * Verifica si hay datos no guardados en la pantalla actual
     */
    fun hasUnsavedChanges(): Boolean {
        return when (navigator.currentScreen) {
            Screen.Profile -> profileScreen.state.hasUnsavedChanges
            Screen.Register -> !registerScreen.state.email.isBlank() || 
                             !registerScreen.state.password.isBlank()
            else -> false
        }
    }
    
    /**
     * Maneja errores de red globalmente
     */
    fun handleNetworkError(error: String) {
        notificationManager.showError(
            "Error de conexión",
            error
        )
    }
    
    /**
     * Maneja éxito de operaciones globalmente
     */
    fun handleSuccess(message: String) {
        notificationManager.showSuccess(
            "Operación exitosa",
            message
        )
    }
    
    /**
     * Estado global de la aplicación
     */
    data class AppState(
        val isInitialized: Boolean = false,
        val isUserLoggedIn: Boolean = false,
        val currentUserId: String? = null,
        val userName: String? = null,
        val userEmail: String? = null,
        val isNetworkAvailable: Boolean = true,
        val appVersion: String = "1.0.0",
        val lastSyncTime: Long? = null,
        val hasUnreadNotifications: Boolean = false,
        val isDarkMode: Boolean = false,
        val language: String = "es" // Español por defecto
    )
    
    private var _appState = AppState()
    val appState: AppState get() = _appState
    
    /**
     * Actualiza el estado de la aplicación
     */
    fun updateAppState(update: (AppState) -> AppState) {
        _appState = update(_appState)
    }
    
    /**
     * Establece el usuario logueado
     */
    fun setLoggedInUser(userId: String, userName: String, userEmail: String) {
        _appState = _appState.copy(
            isUserLoggedIn = true,
            currentUserId = userId,
            userName = userName,
            userEmail = userEmail
        )
    }
    
    /**
     * Obtiene estadísticas generales de la aplicación
     */
    fun getAppStats(): Map<String, Any> {
        return mapOf(
            "totalFavorites" to favoritesScreen.state.favoriteJobs.size,
            "totalApplications" to applicationsScreen.state.applications.size,
            "unreadNotifications" to notificationManager.state.unreadCount,
            "profileCompleteness" to (profileScreen.state.profileStats?.profileCompleteness ?: 0)
        )
    }
}
