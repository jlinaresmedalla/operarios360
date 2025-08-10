package com.operarios360.presentation.screens

import com.operarios360.domain.model.User
import com.operarios360.domain.model.UserType
import com.operarios360.domain.model.Job
import com.operarios360.presentation.navigation.Navigator
import com.operarios360.presentation.navigation.Screen

/**
 * Pantalla de perfil de usuario
 */
class ProfileScreen(private val navigator: Navigator) {
    
    private var _state = ProfileState()
    val state: ProfileState get() = _state
    
    /**
     * Inicializa la pantalla de perfil
     */
    fun initialize() {
        loadUserProfile()
        loadUserApplications()
        loadUserFavorites()
        loadProfileStats()
    }
    
    /**
     * Actualiza el nombre del usuario
     */
    fun onFirstNameChange(firstName: String) {
        _state = _state.copy(
            editableUser = _state.editableUser?.copy(firstName = firstName),
            hasUnsavedChanges = true
        )
    }
    
    /**
     * Actualiza el apellido del usuario
     */
    fun onLastNameChange(lastName: String) {
        _state = _state.copy(
            editableUser = _state.editableUser?.copy(lastName = lastName),
            hasUnsavedChanges = true
        )
    }
    
    /**
     * Actualiza el número de teléfono
     */
    fun onPhoneNumberChange(phoneNumber: String) {
        _state = _state.copy(
            editableUser = _state.editableUser?.copy(phoneNumber = phoneNumber),
            hasUnsavedChanges = true
        )
    }
    
    /**
     * Actualiza la biografía del usuario
     */
    fun onBiographyChange(biography: String) {
        _state = _state.copy(
            biography = biography,
            hasUnsavedChanges = true
        )
    }
    
    /**
     * Actualiza las habilidades del usuario
     */
    fun onSkillsChange(skills: List<String>) {
        _state = _state.copy(
            skills = skills,
            hasUnsavedChanges = true
        )
    }
    
    /**
     * Agrega una nueva habilidad
     */
    fun onAddSkill(skill: String) {
        if (skill.isNotBlank() && !_state.skills.contains(skill)) {
            val updatedSkills = _state.skills + skill
            _state = _state.copy(
                skills = updatedSkills,
                hasUnsavedChanges = true
            )
        }
    }
    
    /**
     * Elimina una habilidad
     */
    fun onRemoveSkill(skill: String) {
        val updatedSkills = _state.skills - skill
        _state = _state.copy(
            skills = updatedSkills,
            hasUnsavedChanges = true
        )
    }
    
    /**
     * Actualiza la experiencia laboral
     */
    fun onExperienceChange(experience: List<WorkExperience>) {
        _state = _state.copy(
            workExperience = experience,
            hasUnsavedChanges = true
        )
    }
    
    /**
     * Cambia el modo de edición
     */
    fun onEditModeToggle() {
        if (_state.isEditMode) {
            // Salir del modo edición - preguntar si guardar cambios
            if (_state.hasUnsavedChanges) {
                _state = _state.copy(showSaveDialog = true)
            } else {
                _state = _state.copy(isEditMode = false)
            }
        } else {
            // Entrar en modo edición
            _state = _state.copy(isEditMode = true)
        }
    }
    
    /**
     * Guarda los cambios del perfil
     */
    fun onSaveChanges() {
        _state = _state.copy(isSaving = true, error = null)
        
        try {
            // TODO: Implementar guardado real
            Thread.sleep(1000) // Simular delay de red
            
            val updatedUser = _state.editableUser
            _state = _state.copy(
                user = updatedUser,
                isSaving = false,
                isEditMode = false,
                hasUnsavedChanges = false,
                showSaveDialog = false,
                successMessage = "Perfil actualizado exitosamente"
            )
        } catch (e: Exception) {
            _state = _state.copy(
                isSaving = false,
                error = "Error al guardar cambios. Intenta nuevamente."
            )
        }
    }
    
    /**
     * Descarta los cambios
     */
    fun onDiscardChanges() {
        _state = _state.copy(
            editableUser = _state.user,
            isEditMode = false,
            hasUnsavedChanges = false,
            showSaveDialog = false
        )
    }
    
    /**
     * Cierra el diálogo de guardar
     */
    fun onDismissSaveDialog() {
        _state = _state.copy(showSaveDialog = false)
    }
    
    /**
     * Cambia la foto de perfil
     */
    fun onChangeProfilePhoto() {
        // TODO: Implementar selección y carga de imagen
        _state = _state.copy(hasUnsavedChanges = true)
    }
    
    /**
     * Navega a aplicaciones del usuario
     */
    fun onViewApplicationsClick() {
        navigator.navigateTo(Screen.Applications)
    }
    
    /**
     * Navega a favoritos del usuario
     */
    fun onViewFavoritesClick() {
        navigator.navigateTo(Screen.Favorites)
    }
    
    /**
     * Navega a configuración
     */
    fun onSettingsClick() {
        // TODO: Implementar pantalla de configuración
    }
    
    /**
     * Cierra sesión
     */
    fun onLogoutClick() {
        _state = _state.copy(showLogoutDialog = true)
    }
    
    /**
     * Confirma el cierre de sesión
     */
    fun onConfirmLogout() {
        // TODO: Limpiar datos de sesión
        navigator.navigateAndClearStack(Screen.Login)
    }
    
    /**
     * Cancela el cierre de sesión
     */
    fun onCancelLogout() {
        _state = _state.copy(showLogoutDialog = false)
    }
    
    /**
     * Navega al detalle de una aplicación
     */
    fun onApplicationClick(job: Job) {
        navigator.navigateTo(Screen.JobDetail.createRoute(job.id))
    }
    
    /**
     * Navega de vuelta
     */
    fun onBackClick() {
        if (_state.hasUnsavedChanges) {
            _state = _state.copy(showSaveDialog = true)
        } else {
            navigator.navigateBack()
        }
    }
    
    /**
     * Carga el perfil del usuario
     */
    private fun loadUserProfile() {
        _state = _state.copy(isLoading = true)
        
        try {
            // TODO: Cargar desde repositorio
            val mockUser = getMockUser()
            _state = _state.copy(
                user = mockUser,
                editableUser = mockUser,
                isLoading = false
            )
            
            // Cargar datos adicionales del perfil
            loadAdditionalProfileData()
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                error = "Error al cargar perfil"
            )
        }
    }
    
    /**
     * Carga datos adicionales del perfil
     */
    private fun loadAdditionalProfileData() {
        // TODO: Cargar desde repositorio
        _state = _state.copy(
            biography = "Operario con 5 años de experiencia en construcción y mantenimiento. " +
                    "Especializado en soldadura y trabajos de altura. Responsable y comprometido con la seguridad.",
            skills = listOf("Soldadura", "Albañilería", "Electricidad básica", "Trabajo en altura", "Operación de herramientas"),
            workExperience = getMockWorkExperience()
        )
    }
    
    /**
     * Carga las aplicaciones del usuario
     */
    private fun loadUserApplications() {
        // TODO: Implementar carga real
        _state = _state.copy(
            recentApplications = getMockRecentApplications()
        )
    }
    
    /**
     * Carga los favoritos del usuario
     */
    private fun loadUserFavorites() {
        // TODO: Implementar carga real
        _state = _state.copy(
            favoriteJobs = getMockFavoriteJobs()
        )
    }
    
    /**
     * Carga estadísticas del perfil
     */
    private fun loadProfileStats() {
        // TODO: Implementar carga real
        _state = _state.copy(
            profileStats = ProfileStats(
                applicationsCount = 12,
                favoritesCount = 8,
                profileViews = 45,
                profileCompleteness = 85
            )
        )
    }
    
    /**
     * Obtiene usuario mock
     */
    private fun getMockUser(): User {
        return User(
            id = "user123",
            email = "juan.perez@email.com",
            firstName = "Juan",
            lastName = "Pérez",
            phoneNumber = "+51 999 888 777",
            profileImageUrl = null,
            isEmailVerified = true,
            userType = UserType.JOB_SEEKER,
            createdAt = System.currentTimeMillis() - (30L * 24 * 60 * 60 * 1000), // 30 días atrás
            updatedAt = System.currentTimeMillis()
        )
    }
    
    /**
     * Obtiene experiencia laboral mock
     */
    private fun getMockWorkExperience(): List<WorkExperience> {
        return listOf(
            WorkExperience(
                id = "exp1",
                jobTitle = "Operario de Construcción",
                company = "Constructora Lima SAC",
                startDate = "2020-01",
                endDate = "2023-12",
                description = "Trabajos de albañilería, encofrado y acabados en proyectos residenciales.",
                isCurrentJob = false
            ),
            WorkExperience(
                id = "exp2",
                jobTitle = "Técnico de Mantenimiento",
                company = "Industrias ABC",
                startDate = "2024-01",
                endDate = null,
                description = "Mantenimiento preventivo y correctivo de equipos industriales.",
                isCurrentJob = true
            )
        )
    }
    
    /**
     * Obtiene aplicaciones recientes mock
     */
    private fun getMockRecentApplications(): List<Job> {
        return listOf(
            Job(
                id = "app1",
                title = "Soldador Industrial",
                company = "MetalPro SAC",
                location = "Lima Norte",
                salary = "S/. 2,000 - S/. 2,500",
                jobType = com.operarios360.domain.model.JobType.FULL_TIME,
                experienceLevel = com.operarios360.domain.model.ExperienceLevel.MID_LEVEL,
                category = com.operarios360.domain.model.JobCategory.MANUFACTURING,
                postedDate = System.currentTimeMillis() - 86400000,
                employerId = "emp1",
                description = "Soldadura de estructuras metálicas",
                requirements = emptyList()
            )
        )
    }
    
    /**
     * Obtiene trabajos favoritos mock
     */
    private fun getMockFavoriteJobs(): List<Job> {
        return listOf(
            Job(
                id = "fav1",
                title = "Técnico Eléctrico",
                company = "Eléctrica Industrial",
                location = "Callao",
                salary = "S/. 1,800 - S/. 2,200",
                jobType = com.operarios360.domain.model.JobType.FULL_TIME,
                experienceLevel = com.operarios360.domain.model.ExperienceLevel.MID_LEVEL,
                category = com.operarios360.domain.model.JobCategory.MAINTENANCE,
                postedDate = System.currentTimeMillis() - 172800000,
                employerId = "emp2",
                description = "Mantenimiento de sistemas eléctricos",
                requirements = emptyList()
            )
        )
    }
    
    /**
     * Experiencia laboral del usuario
     */
    data class WorkExperience(
        val id: String,
        val jobTitle: String,
        val company: String,
        val startDate: String, // Formato YYYY-MM
        val endDate: String?, // null si es trabajo actual
        val description: String,
        val isCurrentJob: Boolean
    )
    
    /**
     * Estadísticas del perfil
     */
    data class ProfileStats(
        val applicationsCount: Int,
        val favoritesCount: Int,
        val profileViews: Int,
        val profileCompleteness: Int // Porcentaje de 0-100
    )
    
    /**
     * Estado de la pantalla de perfil
     */
    data class ProfileState(
        val user: User? = null,
        val editableUser: User? = null,
        val biography: String = "",
        val skills: List<String> = emptyList(),
        val workExperience: List<WorkExperience> = emptyList(),
        val recentApplications: List<Job> = emptyList(),
        val favoriteJobs: List<Job> = emptyList(),
        val profileStats: ProfileStats? = null,
        val isLoading: Boolean = false,
        val isSaving: Boolean = false,
        val isEditMode: Boolean = false,
        val hasUnsavedChanges: Boolean = false,
        val showSaveDialog: Boolean = false,
        val showLogoutDialog: Boolean = false,
        val error: String? = null,
        val successMessage: String? = null
    )
}
