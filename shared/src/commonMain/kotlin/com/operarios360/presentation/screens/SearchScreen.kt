package com.operarios360.presentation.screens

import com.operarios360.domain.model.Job
import com.operarios360.domain.model.JobCategory
import com.operarios360.domain.model.JobType
import com.operarios360.domain.model.ExperienceLevel
import com.operarios360.presentation.navigation.Navigator

/**
 * Pantalla de búsqueda avanzada de empleos
 */
class SearchScreen(private val navigator: Navigator) {
    
    private var _state = SearchState()
    val state: SearchState get() = _state
    
    /**
     * Inicializa la pantalla de búsqueda
     */
    fun initialize() {
        loadRecentSearches()
        loadPopularSearches()
    }
    
    /**
     * Actualiza el texto de búsqueda
     */
    fun onSearchTextChange(searchText: String) {
        _state = _state.copy(searchText = searchText)
    }
    
    /**
     * Realiza la búsqueda
     */
    fun onSearchSubmit() {
        if (_state.searchText.isNotBlank()) {
            addToRecentSearches(_state.searchText)
            performSearch()
        }
    }
    
    /**
     * Actualiza la ubicación de búsqueda
     */
    fun onLocationChange(location: String) {
        _state = _state.copy(selectedLocation = location)
    }
    
    /**
     * Actualiza la categoría seleccionada
     */
    fun onCategoryChange(category: JobCategory?) {
        _state = _state.copy(selectedCategory = category)
    }
    
    /**
     * Actualiza el tipo de trabajo seleccionado
     */
    fun onJobTypeChange(jobType: JobType?) {
        _state = _state.copy(selectedJobType = jobType)
    }
    
    /**
     * Actualiza el nivel de experiencia seleccionado
     */
    fun onExperienceLevelChange(experienceLevel: ExperienceLevel?) {
        _state = _state.copy(selectedExperienceLevel = experienceLevel)
    }
    
    /**
     * Actualiza el rango salarial mínimo
     */
    fun onMinSalaryChange(minSalary: Double?) {
        _state = _state.copy(minSalary = minSalary)
    }
    
    /**
     * Actualiza el rango salarial máximo
     */
    fun onMaxSalaryChange(maxSalary: Double?) {
        _state = _state.copy(maxSalary = maxSalary)
    }
    
    /**
     * Actualiza el filtro de trabajo remoto
     */
    fun onRemoteWorkChange(isRemote: Boolean) {
        _state = _state.copy(isRemoteOnly = isRemote)
    }
    
    /**
     * Limpia todos los filtros
     */
    fun onClearFilters() {
        _state = _state.copy(
            selectedLocation = "",
            selectedCategory = null,
            selectedJobType = null,
            selectedExperienceLevel = null,
            minSalary = null,
            maxSalary = null,
            isRemoteOnly = false
        )
    }
    
    /**
     * Selecciona una búsqueda reciente
     */
    fun onRecentSearchClick(searchText: String) {
        _state = _state.copy(searchText = searchText)
        performSearch()
    }
    
    /**
     * Navega al detalle de un trabajo
     */
    fun onJobClick(job: Job) {
        navigator.navigateTo(com.operarios360.presentation.navigation.Screen.JobDetail.createRoute(job.id))
    }
    
    /**
     * Navega de vuelta
     */
    fun onBackClick() {
        navigator.navigateBack()
    }
    
    /**
     * Realiza la búsqueda con filtros aplicados
     */
    private fun performSearch() {
        _state = _state.copy(isLoading = true, error = null)
        
        try {
            // TODO: Implementar búsqueda real con API
            val searchResults = getMockSearchResults()
            val filteredResults = applyFilters(searchResults)
            
            _state = _state.copy(
                searchResults = filteredResults,
                isLoading = false,
                hasSearched = true
            )
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                error = "Error en la búsqueda. Intenta nuevamente."
            )
        }
    }
    
    /**
     * Aplica filtros a los resultados de búsqueda
     */
    private fun applyFilters(jobs: List<Job>): List<Job> {
        return jobs.filter { job ->
            // Filtro por texto de búsqueda
            val matchesSearch = if (_state.searchText.isBlank()) {
                true
            } else {
                job.title.contains(_state.searchText, ignoreCase = true) ||
                job.company.contains(_state.searchText, ignoreCase = true) ||
                job.description.contains(_state.searchText, ignoreCase = true)
            }
            
            // Filtro por ubicación
            val matchesLocation = if (_state.selectedLocation.isBlank()) {
                true
            } else {
                job.location.contains(_state.selectedLocation, ignoreCase = true)
            }
            
            // Filtro por categoría
            val matchesCategory = _state.selectedCategory?.let { category ->
                job.category == category
            } ?: true
            
            // Filtro por tipo de trabajo
            val matchesJobType = _state.selectedJobType?.let { jobType ->
                job.jobType == jobType
            } ?: true
            
            // Filtro por nivel de experiencia
            val matchesExperience = _state.selectedExperienceLevel?.let { level ->
                job.experienceLevel == level
            } ?: true
            
            // Filtro por trabajo remoto
            val matchesRemote = if (_state.isRemoteOnly) job.isRemote else true
            
            // Filtro por salario (simplificado - asumir formato "S/. min - max")
            val matchesSalary = try {
                val salaryNumbers = job.salary.replace("S/.", "").replace(",", "")
                    .split("-").map { it.trim().toDoubleOrNull() }
                
                if (salaryNumbers.size >= 2) {
                    val jobMinSalary = salaryNumbers[0] ?: 0.0
                    val jobMaxSalary = salaryNumbers[1] ?: Double.MAX_VALUE
                    
                    val matchesMin = _state.minSalary?.let { minSalary ->
                        jobMaxSalary >= minSalary
                    } ?: true
                    
                    val matchesMax = _state.maxSalary?.let { maxSalary ->
                        jobMinSalary <= maxSalary
                    } ?: true
                    
                    matchesMin && matchesMax
                } else {
                    true
                }
            } catch (e: Exception) {
                true
            }
            
            matchesSearch && matchesLocation && matchesCategory && 
            matchesJobType && matchesExperience && matchesRemote && matchesSalary
        }
    }
    
    /**
     * Carga búsquedas recientes del usuario
     */
    private fun loadRecentSearches() {
        // TODO: Cargar desde base de datos local
        _state = _state.copy(
            recentSearches = listOf(
                "Operario construcción",
                "Técnico mantenimiento",
                "Conductor",
                "Seguridad"
            )
        )
    }
    
    /**
     * Carga búsquedas populares
     */
    private fun loadPopularSearches() {
        // TODO: Cargar desde API
        _state = _state.copy(
            popularSearches = listOf(
                "Construcción Lima",
                "Mantenimiento industrial",
                "Operador montacargas",
                "Limpieza oficinas",
                "Seguridad nocturna"
            )
        )
    }
    
    /**
     * Agrega una búsqueda a las búsquedas recientes
     */
    private fun addToRecentSearches(searchText: String) {
        val currentRecent = _state.recentSearches.toMutableList()
        currentRecent.remove(searchText) // Remover si ya existe
        currentRecent.add(0, searchText) // Agregar al inicio
        
        // Mantener solo las últimas 10 búsquedas
        if (currentRecent.size > 10) {
            currentRecent.removeAt(currentRecent.size - 1)
        }
        
        _state = _state.copy(recentSearches = currentRecent)
        // TODO: Persistir en base de datos local
    }
    
    /**
     * Obtiene resultados de búsqueda mock
     */
    private fun getMockSearchResults(): List<Job> {
        return listOf(
            Job(
                id = "4",
                title = "Soldador Industrial",
                description = "Se requiere soldador con experiencia en estructuras metálicas para proyecto industrial.",
                requirements = listOf("Certificación en soldadura", "Experiencia 3+ años", "Disponibilidad turnos rotativos"),
                location = "San Juan de Lurigancho",
                company = "MetalPro SAC",
                salary = "S/. 2,000 - S/. 2,500",
                jobType = JobType.FULL_TIME,
                experienceLevel = ExperienceLevel.MID_LEVEL,
                category = JobCategory.MANUFACTURING,
                postedDate = System.currentTimeMillis() - 86400000,
                employerId = "emp4",
                benefits = listOf("Seguro complementario", "Uniforme", "Bonos")
            ),
            Job(
                id = "5",
                title = "Auxiliar de Limpieza",
                description = "Limpieza de oficinas corporativas en zona empresarial de San Isidro.",
                requirements = listOf("Experiencia en limpieza", "Disponibilidad horario nocturno", "Responsabilidad"),
                location = "San Isidro",
                company = "Clean Corp",
                salary = "S/. 1,000 - S/. 1,200",
                jobType = JobType.PART_TIME,
                experienceLevel = ExperienceLevel.ENTRY_LEVEL,
                category = JobCategory.CLEANING,
                postedDate = System.currentTimeMillis() - 172800000,
                employerId = "emp5",
                benefits = listOf("Horario flexible", "Propinas"),
                isRemote = false
            ),
            Job(
                id = "6",
                title = "Desarrollador Backend Remoto",
                description = "Desarrollo de APIs y microservicios para startup tecnológica.",
                requirements = listOf("Python/Java", "Base de datos", "APIs REST", "Git"),
                location = "Remoto",
                company = "TechStart",
                salary = "S/. 4,000 - S/. 6,000",
                jobType = JobType.FULL_TIME,
                experienceLevel = ExperienceLevel.MID_LEVEL,
                category = JobCategory.TECHNOLOGY,
                postedDate = System.currentTimeMillis() - 259200000,
                employerId = "emp6",
                benefits = listOf("Trabajo remoto", "Equipos", "Capacitaciones"),
                isRemote = true
            )
        )
    }
    
    /**
     * Estado de la pantalla de búsqueda
     */
    data class SearchState(
        val searchText: String = "",
        val selectedLocation: String = "",
        val selectedCategory: JobCategory? = null,
        val selectedJobType: JobType? = null,
        val selectedExperienceLevel: ExperienceLevel? = null,
        val minSalary: Double? = null,
        val maxSalary: Double? = null,
        val isRemoteOnly: Boolean = false,
        val searchResults: List<Job> = emptyList(),
        val recentSearches: List<String> = emptyList(),
        val popularSearches: List<String> = emptyList(),
        val isLoading: Boolean = false,
        val error: String? = null,
        val hasSearched: Boolean = false
    )
}
