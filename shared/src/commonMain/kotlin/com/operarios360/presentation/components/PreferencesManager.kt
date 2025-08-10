package com.operarios360.presentation.components

/**
 * Administrador de preferencias y configuración de la aplicación
 */
class PreferencesManager {
    
    /**
     * Preferencias de la aplicación
     */
    data class AppPreferences(
        val isDarkMode: Boolean = false,
        val language: String = "es", // es, en
        val notificationsEnabled: Boolean = true,
        val emailNotifications: Boolean = true,
        val pushNotifications: Boolean = true,
        val jobRecommendations: Boolean = true,
        val applicationUpdates: Boolean = true,
        val marketingEmails: Boolean = false,
        val autoSaveSearches: Boolean = true,
        val showSalaryInResults: Boolean = true,
        val preferredRadius: Int = 25, // km
        val preferredWorkType: String = "any", // full_time, part_time, contract, any
        val lastSearchLocation: String = "",
        val isFirstLaunch: Boolean = true,
        val hasCompletedOnboarding: Boolean = false,
        val biometricAuthEnabled: Boolean = false,
        val cacheExpirationHours: Int = 24
    )
    
    /**
     * Configuración de búsqueda por defecto
     */
    data class SearchDefaults(
        val defaultLocation: String = "Lima, Perú",
        val defaultRadius: Int = 25,
        val defaultSortBy: String = "relevance", // relevance, date, salary
        val rememberFilters: Boolean = true,
        val autoCompleteEnabled: Boolean = true,
        val savedSearchesLimit: Int = 10
    )
    
    /**
     * Configuración de privacidad
     */
    data class PrivacySettings(
        val profileVisibility: ProfileVisibility = ProfileVisibility.PUBLIC,
        val showEmailToEmployers: Boolean = false,
        val showPhoneToEmployers: Boolean = false,
        val allowProfileIndexing: Boolean = true,
        val shareAnalytics: Boolean = true,
        val locationTracking: Boolean = false
    )
    
    /**
     * Niveles de visibilidad del perfil
     */
    enum class ProfileVisibility(val displayName: String) {
        PUBLIC("Público"),
        REGISTERED_USERS("Solo usuarios registrados"),
        PRIVATE("Privado")
    }
    
    /**
     * Configuración de accesibilidad
     */
    data class AccessibilitySettings(
        val fontSize: FontSize = FontSize.MEDIUM,
        val highContrast: Boolean = false,
        val screenReaderOptimized: Boolean = false,
        val reducedAnimations: Boolean = false,
        val voiceOverEnabled: Boolean = false
    )
    
    /**
     * Tamaños de fuente
     */
    enum class FontSize(val displayName: String, val scale: Float) {
        SMALL("Pequeña", 0.85f),
        MEDIUM("Mediana", 1.0f),
        LARGE("Grande", 1.15f),
        EXTRA_LARGE("Extra grande", 1.3f)
    }
    
    private var _appPreferences = AppPreferences()
    private var _searchDefaults = SearchDefaults()
    private var _privacySettings = PrivacySettings()
    private var _accessibilitySettings = AccessibilitySettings()
    
    val appPreferences: AppPreferences get() = _appPreferences
    val searchDefaults: SearchDefaults get() = _searchDefaults
    val privacySettings: PrivacySettings get() = _privacySettings
    val accessibilitySettings: AccessibilitySettings get() = _accessibilitySettings
    
    /**
     * Actualiza las preferencias de la aplicación
     */
    fun updateAppPreferences(update: (AppPreferences) -> AppPreferences) {
        _appPreferences = update(_appPreferences)
        savePreferences()
    }
    
    /**
     * Actualiza las configuraciones de búsqueda por defecto
     */
    fun updateSearchDefaults(update: (SearchDefaults) -> SearchDefaults) {
        _searchDefaults = update(_searchDefaults)
        savePreferences()
    }
    
    /**
     * Actualiza las configuraciones de privacidad
     */
    fun updatePrivacySettings(update: (PrivacySettings) -> PrivacySettings) {
        _privacySettings = update(_privacySettings)
        savePreferences()
    }
    
    /**
     * Actualiza las configuraciones de accesibilidad
     */
    fun updateAccessibilitySettings(update: (AccessibilitySettings) -> AccessibilitySettings) {
        _accessibilitySettings = update(_accessibilitySettings)
        savePreferences()
    }
    
    /**
     * Cambia el tema de la aplicación
     */
    fun toggleDarkMode() {
        updateAppPreferences { it.copy(isDarkMode = !it.isDarkMode) }
    }
    
    /**
     * Cambia el idioma de la aplicación
     */
    fun setLanguage(language: String) {
        updateAppPreferences { it.copy(language = language) }
    }
    
    /**
     * Habilita/deshabilita notificaciones
     */
    fun setNotificationsEnabled(enabled: Boolean) {
        updateAppPreferences { 
            it.copy(
                notificationsEnabled = enabled,
                pushNotifications = if (enabled) it.pushNotifications else false,
                emailNotifications = if (enabled) it.emailNotifications else false
            )
        }
    }
    
    /**
     * Completa el onboarding
     */
    fun completeOnboarding() {
        updateAppPreferences { 
            it.copy(
                hasCompletedOnboarding = true,
                isFirstLaunch = false
            )
        }
    }
    
    /**
     * Restablece todas las preferencias a valores por defecto
     */
    fun resetToDefaults() {
        _appPreferences = AppPreferences()
        _searchDefaults = SearchDefaults()
        _privacySettings = PrivacySettings()
        _accessibilitySettings = AccessibilitySettings()
        savePreferences()
    }
    
    /**
     * Exporta configuraciones para respaldo
     */
    fun exportSettings(): Map<String, Any> {
        return mapOf(
            "appPreferences" to _appPreferences,
            "searchDefaults" to _searchDefaults,
            "privacySettings" to _privacySettings,
            "accessibilitySettings" to _accessibilitySettings,
            "exportDate" to System.currentTimeMillis()
        )
    }
    
    /**
     * Importa configuraciones desde respaldo
     */
    fun importSettings(settings: Map<String, Any>): Boolean {
        return try {
            // TODO: Implementar importación segura con validación
            // _appPreferences = settings["appPreferences"] as AppPreferences
            // _searchDefaults = settings["searchDefaults"] as SearchDefaults
            // etc.
            savePreferences()
            true
        } catch (e: Exception) {
            false
        }
    }
    
    /**
     * Verifica si las notificaciones están habilitadas
     */
    fun areNotificationsEnabled(): Boolean {
        return _appPreferences.notificationsEnabled
    }
    
    /**
     * Verifica si es el primer inicio de la aplicación
     */
    fun isFirstLaunch(): Boolean {
        return _appPreferences.isFirstLaunch
    }
    
    /**
     * Verifica si el onboarding está completo
     */
    fun hasCompletedOnboarding(): Boolean {
        return _appPreferences.hasCompletedOnboarding
    }
    
    /**
     * Obtiene la configuración de tema
     */
    fun isDarkModeEnabled(): Boolean {
        return _appPreferences.isDarkMode
    }
    
    /**
     * Obtiene el idioma actual
     */
    fun getCurrentLanguage(): String {
        return _appPreferences.language
    }
    
    /**
     * Guarda las preferencias (implementación específica por plataforma)
     */
    private fun savePreferences() {
        // TODO: Implementar persistencia específica por plataforma
        // Android: SharedPreferences
        // iOS: UserDefaults
        // Por ahora solo mantener en memoria
    }
    
    /**
     * Carga las preferencias (implementación específica por plataforma)
     */
    fun loadPreferences() {
        // TODO: Implementar carga específica por plataforma
        // Por ahora usar valores por defecto
    }
    
    /**
     * Obtiene idiomas disponibles
     */
    fun getAvailableLanguages(): List<Pair<String, String>> {
        return listOf(
            "es" to "Español",
            "en" to "English"
        )
    }
    
    /**
     * Obtiene configuraciones de notificación disponibles
     */
    fun getNotificationCategories(): List<NotificationCategory> {
        return listOf(
            NotificationCategory(
                id = "job_recommendations",
                name = "Recomendaciones de trabajo",
                description = "Nuevos trabajos que coinciden con tu perfil",
                enabled = _appPreferences.jobRecommendations
            ),
            NotificationCategory(
                id = "application_updates",
                name = "Actualizaciones de aplicaciones",
                description = "Cambios en el estado de tus aplicaciones",
                enabled = _appPreferences.applicationUpdates
            ),
            NotificationCategory(
                id = "marketing",
                name = "Promociones y ofertas",
                description = "Información sobre nuevas características y ofertas",
                enabled = _appPreferences.marketingEmails
            )
        )
    }
    
    /**
     * Categoría de notificación
     */
    data class NotificationCategory(
        val id: String,
        val name: String,
        val description: String,
        val enabled: Boolean
    )
}
