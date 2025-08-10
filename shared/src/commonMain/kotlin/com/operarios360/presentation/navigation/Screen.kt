package com.operarios360.presentation.navigation

/**
 * Sealed class que representa las diferentes pantallas de la aplicación
 */
sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object Home : Screen("home")
    object JobDetail : Screen("job_detail/{jobId}") {
        fun createRoute(jobId: String) = "job_detail/$jobId"
    }
    object Profile : Screen("profile")
    object Search : Screen("search")
    object Favorites : Screen("favorites")
    object Applications : Screen("applications")
    object Settings : Screen("settings")
    object Notifications : Screen("notifications")
    object EditProfile : Screen("edit_profile")
    object JobApplication : Screen("job_application/{jobId}") {
        fun createRoute(jobId: String) = "job_application/$jobId"
    }
    object CompanyProfile : Screen("company_profile/{companyId}") {
        fun createRoute(companyId: String) = "company_profile/$companyId"
    }
    object SavedSearches : Screen("saved_searches")
    object Help : Screen("help")
    object About : Screen("about")
    object Terms : Screen("terms")
    object Privacy : Screen("privacy")
    object ForgotPassword : Screen("forgot_password")
    object ChangePassword : Screen("change_password")
    object DeleteAccount : Screen("delete_account")
    
    companion object {
        /**
         * Convierte una ruta a Screen
         */
        fun fromRoute(route: String): Screen {
            return when {
                route == Splash.route -> Splash
                route == Login.route -> Login
                route == Register.route -> Register
                route == Home.route -> Home
                route.startsWith("job_detail/") -> JobDetail
                route == Profile.route -> Profile
                route == Search.route -> Search
                route == Favorites.route -> Favorites
                route == Applications.route -> Applications
                route == Settings.route -> Settings
                route == Notifications.route -> Notifications
                route == EditProfile.route -> EditProfile
                route.startsWith("job_application/") -> JobApplication
                route.startsWith("company_profile/") -> CompanyProfile
                route == SavedSearches.route -> SavedSearches
                route == Help.route -> Help
                route == About.route -> About
                route == Terms.route -> Terms
                route == Privacy.route -> Privacy
                route == ForgotPassword.route -> ForgotPassword
                route == ChangePassword.route -> ChangePassword
                route == DeleteAccount.route -> DeleteAccount
                else -> Home
            }
        }
        
        /**
         * Extrae el parámetro de ID de una ruta
         */
        fun extractIdFromRoute(route: String, pattern: String): String? {
            val routeParts = route.split("/")
            val patternParts = pattern.split("/")
            
            for (i in patternParts.indices) {
                if (patternParts[i].startsWith("{") && patternParts[i].endsWith("}")) {
                    return routeParts.getOrNull(i)
                }
            }
            return null
        }
        
        /**
         * Extrae el ID del trabajo de una ruta de detalle de trabajo
         */
        fun extractJobIdFromRoute(route: String): String? {
            return extractIdFromRoute(route, JobDetail.route)
        }
        
        /**
         * Extrae el ID de la empresa de una ruta de perfil de empresa
         */
        fun extractCompanyIdFromRoute(route: String): String? {
            return extractIdFromRoute(route, CompanyProfile.route)
        }
        
        /**
         * Verifica si una pantalla requiere autenticación
         */
        fun requiresAuthentication(screen: Screen): Boolean {
            return when (screen) {
                Splash, Login, Register, ForgotPassword, Terms, Privacy, About, Help -> false
                else -> true
            }
        }
        
        /**
         * Verifica si una pantalla es parte del flujo principal de la app
         */
        fun isMainFlow(screen: Screen): Boolean {
            return when (screen) {
                Home, Search, Favorites, Applications, Profile -> true
                else -> false
            }
        }
        
        /**
         * Obtiene el título de la pantalla para mostrar en la UI
         */
        fun getScreenTitle(screen: Screen): String {
            return when (screen) {
                Splash -> "Operarios 360"
                Login -> "Iniciar Sesión"
                Register -> "Crear Cuenta"
                Home -> "Inicio"
                JobDetail -> "Detalle del Trabajo"
                Profile -> "Mi Perfil"
                Search -> "Buscar Trabajos"
                Favorites -> "Mis Favoritos"
                Applications -> "Mis Aplicaciones"
                Settings -> "Configuración"
                Notifications -> "Notificaciones"
                EditProfile -> "Editar Perfil"
                JobApplication -> "Aplicar al Trabajo"
                CompanyProfile -> "Perfil de Empresa"
                SavedSearches -> "Búsquedas Guardadas"
                Help -> "Ayuda"
                About -> "Acerca de"
                Terms -> "Términos y Condiciones"
                Privacy -> "Política de Privacidad"
                ForgotPassword -> "Recuperar Contraseña"
                ChangePassword -> "Cambiar Contraseña"
                DeleteAccount -> "Eliminar Cuenta"
            }
        }
        
        /**
         * Verifica si la pantalla debe mostrar el botón de retroceso
         */
        fun showBackButton(screen: Screen): Boolean {
            return when (screen) {
                Splash, Login, Home -> false
                else -> true
            }
        }
        
        /**
         * Verifica si la pantalla debe mostrar la barra de navegación inferior
         */
        fun showBottomNavigation(screen: Screen): Boolean {
            return isMainFlow(screen)
        }
    }
}
