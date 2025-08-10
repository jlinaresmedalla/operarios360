package com.operarios360.presentation.screens

import com.operarios360.domain.model.Job
import com.operarios360.domain.model.JobCategory
import com.operarios360.domain.model.JobType
import com.operarios360.domain.model.ExperienceLevel
import com.operarios360.presentation.navigation.Navigator
import com.operarios360.presentation.navigation.Screen

/**
 * Pantalla de trabajos favoritos del usuario
 */
class FavoritesScreen(private val navigator: Navigator) {
    
    private var _state = FavoritesState()
    val state: FavoritesState get() = _state
    
    /**
     * Inicializa la pantalla de favoritos
     */
    fun initialize() {
        loadFavoriteJobs()
    }
    
    /**
     * Refresca la lista de favoritos
     */
    fun onRefresh() {
        _state = _state.copy(isRefreshing = true)
        loadFavoriteJobs()
    }
    
    /**
     * Navega al detalle de un trabajo
     */
    fun onJobClick(job: Job) {
        navigator.navigateTo(Screen.JobDetail.createRoute(job.id))
    }
    
    /**
     * Quita un trabajo de favoritos
     */
    fun onRemoveFromFavorites(job: Job) {
        _state = _state.copy(isLoading = true)
        
        try {
            // TODO: Implementar eliminación real
            val updatedFavorites = _state.favoriteJobs.filter { it.id != job.id }
            _state = _state.copy(
                favoriteJobs = updatedFavorites,
                isLoading = false,
                successMessage = "Trabajo eliminado de favoritos"
            )
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                error = "Error al eliminar de favoritos"
            )
        }
    }
    
    /**
     * Aplica a un trabajo desde favoritos
     */
    fun onApplyToJob(job: Job) {
        _state = _state.copy(isLoading = true)
        
        try {
            // TODO: Implementar aplicación real
            Thread.sleep(1000)
            
            val updatedJob = job.copy(applicationsCount = job.applicationsCount + 1)
            val updatedFavorites = _state.favoriteJobs.map { 
                if (it.id == job.id) updatedJob else it 
            }
            
            _state = _state.copy(
                favoriteJobs = updatedFavorites,
                isLoading = false,
                successMessage = "Aplicación enviada exitosamente"
            )
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                error = "Error al enviar aplicación"
            )
        }
    }
    
    /**
     * Comparte un trabajo
     */
    fun onShareJob(job: Job) {
        // TODO: Implementar funcionalidad de compartir
        val shareText = "¡Mira este trabajo en Operarios 360!\n\n" +
                "${job.title} en ${job.company}\n" +
                "Ubicación: ${job.location}\n" +
                "Salario: ${job.salary}"
        
        // Aquí se implementaría la funcionalidad de compartir específica de cada plataforma
    }
    
    /**
     * Filtra favoritos por categoría
     */
    fun onCategoryFilter(category: JobCategory?) {
        _state = _state.copy(selectedCategory = category)
        filterFavorites()
    }
    
    /**
     * Ordena los favoritos
     */
    fun onSortChange(sortBy: SortOption) {
        _state = _state.copy(sortBy = sortBy)
        sortFavorites()
    }
    
    /**
     * Busca en favoritos
     */
    fun onSearchInFavorites(searchText: String) {
        _state = _state.copy(searchText = searchText)
        searchFavorites()
    }
    
    /**
     * Limpia todos los favoritos
     */
    fun onClearAllFavorites() {
        _state = _state.copy(showClearAllDialog = true)
    }
    
    /**
     * Confirma limpiar todos los favoritos
     */
    fun onConfirmClearAll() {
        _state = _state.copy(isLoading = true)
        
        try {
            // TODO: Implementar limpieza real
            _state = _state.copy(
                favoriteJobs = emptyList(),
                filteredJobs = emptyList(),
                isLoading = false,
                showClearAllDialog = false,
                successMessage = "Todos los favoritos han sido eliminados"
            )
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                error = "Error al limpiar favoritos"
            )
        }
    }
    
    /**
     * Cancela limpiar favoritos
     */
    fun onCancelClearAll() {
        _state = _state.copy(showClearAllDialog = false)
    }
    
    /**
     * Navega de vuelta
     */
    fun onBackClick() {
        navigator.navigateBack()
    }
    
    /**
     * Carga los trabajos favoritos
     */
    private fun loadFavoriteJobs() {
        _state = _state.copy(isLoading = true, error = null)
        
        try {
            // TODO: Cargar desde repositorio real
            val favoriteJobs = getMockFavoriteJobs()
            _state = _state.copy(
                favoriteJobs = favoriteJobs,
                filteredJobs = favoriteJobs,
                isLoading = false,
                isRefreshing = false
            )
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                isRefreshing = false,
                error = "Error al cargar favoritos"
            )
        }
    }
    
    /**
     * Filtra los favoritos por categoría
     */
    private fun filterFavorites() {
        val filtered = if (_state.selectedCategory != null) {
            _state.favoriteJobs.filter { it.category == _state.selectedCategory }
        } else {
            _state.favoriteJobs
        }
        
        _state = _state.copy(filteredJobs = filtered)
        searchFavorites() // Aplicar búsqueda también
    }
    
    /**
     * Busca en los favoritos
     */
    private fun searchFavorites() {
        val searchText = _state.searchText
        val filtered = if (searchText.isBlank()) {
            _state.filteredJobs
        } else {
            _state.filteredJobs.filter { job ->
                job.title.contains(searchText, ignoreCase = true) ||
                job.company.contains(searchText, ignoreCase = true) ||
                job.location.contains(searchText, ignoreCase = true)
            }
        }
        
        _state = _state.copy(filteredJobs = filtered)
    }
    
    /**
     * Ordena los favoritos
     */
    private fun sortFavorites() {
        val sorted = when (_state.sortBy) {
            SortOption.DATE_ADDED -> _state.filteredJobs.sortedByDescending { it.postedDate }
            SortOption.SALARY_HIGH_LOW -> _state.filteredJobs.sortedByDescending { extractSalaryForSort(it.salary) }
            SortOption.SALARY_LOW_HIGH -> _state.filteredJobs.sortedBy { extractSalaryForSort(it.salary) }
            SortOption.COMPANY_NAME -> _state.filteredJobs.sortedBy { it.company }
            SortOption.LOCATION -> _state.filteredJobs.sortedBy { it.location }
        }
        
        _state = _state.copy(filteredJobs = sorted)
    }
    
    /**
     * Extrae valor numérico del salario para ordenamiento
     */
    private fun extractSalaryForSort(salary: String): Double {
        return try {
            val numbers = salary.replace("S/.", "").replace(",", "")
                .split("-").map { it.trim().toDoubleOrNull() ?: 0.0 }
            numbers.average()
        } catch (e: Exception) {
            0.0
        }
    }
    
    /**
     * Obtiene trabajos favoritos mock
     */
    private fun getMockFavoriteJobs(): List<Job> {
        return listOf(
            Job(
                id = "fav1",
                title = "Técnico Eléctrico Senior",
                description = "Instalación y mantenimiento de sistemas eléctricos industriales.",
                requirements = listOf("Técnico electricista", "5+ años experiencia", "Certificación vigente"),
                location = "Callao",
                company = "Eléctrica Industrial SAC",
                salary = "S/. 2,500 - S/. 3,000",
                jobType = JobType.FULL_TIME,
                experienceLevel = ExperienceLevel.SENIOR_LEVEL,
                category = JobCategory.MAINTENANCE,
                postedDate = System.currentTimeMillis() - 86400000,
                employerId = "emp1",
                benefits = listOf("Seguro médico", "Bonos", "Capacitación")
            ),
            Job(
                id = "fav2",
                title = "Operador de Grúa",
                description = "Operación de grúa torre para proyecto de construcción de edificios.",
                requirements = listOf("Licencia de grúa vigente", "Experiencia 3+ años", "Disponibilidad completa"),
                location = "Miraflores",
                company = "Constructora Premium",
                salary = "S/. 3,000 - S/. 3,500",
                jobType = JobType.FULL_TIME,
                experienceLevel = ExperienceLevel.MID_LEVEL,
                category = JobCategory.CONSTRUCTION,
                postedDate = System.currentTimeMillis() - 172800000,
                employerId = "emp2",
                benefits = listOf("Seguro de vida", "Alimentación", "Transporte")
            ),
            Job(
                id = "fav3",
                title = "Supervisor de Seguridad",
                description = "Supervisión de protocolos de seguridad en planta industrial.",
                requirements = listOf("Ing. Industrial o afín", "Experiencia en seguridad", "Liderazgo"),
                location = "Ate",
                company = "Industrias Seguras",
                salary = "S/. 4,000 - S/. 4,500",
                jobType = JobType.FULL_TIME,
                experienceLevel = ExperienceLevel.SENIOR_LEVEL,
                category = JobCategory.SECURITY,
                postedDate = System.currentTimeMillis() - 259200000,
                employerId = "emp3",
                benefits = listOf("Seguro familiar", "Bonos anuales", "Auto asignado")
            ),
            Job(
                id = "fav4",
                title = "Mecánico Automotriz",
                description = "Mantenimiento y reparación de vehículos de carga pesada.",
                requirements = listOf("Técnico mecánico", "Experiencia en pesados", "Herramientas propias"),
                location = "La Victoria",
                company = "Talleres Unidos",
                salary = "S/. 2,000 - S/. 2,800",
                jobType = JobType.FULL_TIME,
                experienceLevel = ExperienceLevel.MID_LEVEL,
                category = JobCategory.MAINTENANCE,
                postedDate = System.currentTimeMillis() - 345600000,
                employerId = "emp4",
                benefits = listOf("Comisiones", "Capacitación técnica")
            )
        )
    }
    
    /**
     * Opciones de ordenamiento
     */
    enum class SortOption(val displayName: String) {
        DATE_ADDED("Fecha agregado"),
        SALARY_HIGH_LOW("Salario (Mayor a menor)"),
        SALARY_LOW_HIGH("Salario (Menor a mayor)"),
        COMPANY_NAME("Nombre empresa"),
        LOCATION("Ubicación")
    }
    
    /**
     * Estado de la pantalla de favoritos
     */
    data class FavoritesState(
        val favoriteJobs: List<Job> = emptyList(),
        val filteredJobs: List<Job> = emptyList(),
        val selectedCategory: JobCategory? = null,
        val sortBy: SortOption = SortOption.DATE_ADDED,
        val searchText: String = "",
        val isLoading: Boolean = false,
        val isRefreshing: Boolean = false,
        val error: String? = null,
        val successMessage: String? = null,
        val showClearAllDialog: Boolean = false
    )
}
