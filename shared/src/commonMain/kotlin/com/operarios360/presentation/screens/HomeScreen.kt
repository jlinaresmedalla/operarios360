package com.operarios360.presentation.screens

import com.operarios360.domain.model.Job
import com.operarios360.domain.model.JobCategory
import com.operarios360.domain.model.JobType
import com.operarios360.presentation.navigation.Navigator
import com.operarios360.presentation.navigation.Screen

/**
 * Pantalla principal que muestra la lista de trabajos disponibles
 */
class HomeScreen(private val navigator: Navigator) {
    
    private var _state = HomeState()
    val state: HomeState get() = _state
    
    /**
     * Inicializa la pantalla home
     */
    fun initialize() {
        loadJobs()
        loadFeaturedJobs()
    }
    
    /**
     * Actualiza el texto de búsqueda
     */
    fun onSearchTextChange(searchText: String) {
        _state = _state.copy(searchText = searchText)
        if (searchText.length >= 3) {
            searchJobs(searchText)
        } else if (searchText.isEmpty()) {
            loadJobs()
        }
    }
    
    /**
     * Realiza la búsqueda de trabajos
     */
    fun onSearchSubmit() {
        if (_state.searchText.isNotBlank()) {
            searchJobs(_state.searchText)
        }
    }
    
    /**
     * Filtra trabajos por categoría
     */
    fun onCategorySelected(category: JobCategory?) {
        _state = _state.copy(selectedCategory = category)
        filterJobs()
    }
    
    /**
     * Navega a la pantalla de detalle del trabajo
     */
    fun onJobClick(job: Job) {
        navigator.navigateTo(Screen.JobDetail.createRoute(job.id))
    }
    
    /**
     * Navega a la pantalla de perfil
     */
    fun onProfileClick() {
        navigator.navigateTo(Screen.Profile)
    }
    
    /**
     * Navega a la pantalla de búsqueda avanzada
     */
    fun onAdvancedSearchClick() {
        navigator.navigateTo(Screen.Search)
    }
    
    /**
     * Navega a la pantalla de favoritos
     */
    fun onFavoritesClick() {
        navigator.navigateTo(Screen.Favorites)
    }
    
    /**
     * Navega a la pantalla de aplicaciones
     */
    fun onApplicationsClick() {
        navigator.navigateTo(Screen.Applications)
    }
    
    /**
     * Refresca la lista de trabajos
     */
    fun onRefresh() {
        _state = _state.copy(isRefreshing = true)
        loadJobs()
    }
    
    /**
     * Carga la lista de trabajos
     */
    private fun loadJobs() {
        _state = _state.copy(isLoading = true, error = null)
        
        // TODO: Implementar llamada al repositorio
        try {
            // Simulación de datos
            val mockJobs = getMockJobs()
            _state = _state.copy(
                jobs = mockJobs,
                isLoading = false,
                isRefreshing = false
            )
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                isRefreshing = false,
                error = "Error al cargar trabajos"
            )
        }
    }
    
    /**
     * Carga trabajos destacados
     */
    private fun loadFeaturedJobs() {
        // TODO: Implementar carga de trabajos destacados
        val featuredJobs = getMockJobs().take(3)
        _state = _state.copy(featuredJobs = featuredJobs)
    }
    
    /**
     * Busca trabajos por texto
     */
    private fun searchJobs(query: String) {
        _state = _state.copy(isLoading = true)
        
        // TODO: Implementar búsqueda real
        try {
            val filteredJobs = getMockJobs().filter { job ->
                job.title.contains(query, ignoreCase = true) ||
                job.company.contains(query, ignoreCase = true) ||
                job.description.contains(query, ignoreCase = true)
            }
            _state = _state.copy(
                jobs = filteredJobs,
                isLoading = false
            )
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                error = "Error en la búsqueda"
            )
        }
    }
    
    /**
     * Filtra trabajos por categoría seleccionada
     */
    private fun filterJobs() {
        val selectedCategory = _state.selectedCategory
        if (selectedCategory != null) {
            val filteredJobs = getMockJobs().filter { it.category == selectedCategory }
            _state = _state.copy(jobs = filteredJobs)
        } else {
            loadJobs()
        }
    }
    
    /**
     * Obtiene trabajos de prueba (mock data)
     */
    private fun getMockJobs(): List<Job> {
        return listOf(
            Job(
                id = "1",
                title = "Operario de Construcción",
                description = "Se busca operario con experiencia en construcción civil para obra en Lima Norte.",
                requirements = listOf("Experiencia mínima 2 años", "Disponibilidad inmediata", "Conocimientos en albañilería"),
                location = "Lima Norte",
                company = "Constructora ABC",
                salary = "S/. 1,200 - S/. 1,500",
                jobType = JobType.FULL_TIME,
                experienceLevel = com.operarios360.domain.model.ExperienceLevel.MID_LEVEL,
                category = JobCategory.CONSTRUCTION,
                postedDate = System.currentTimeMillis() - 86400000, // 1 día atrás
                employerId = "emp1",
                benefits = listOf("Seguro de salud", "Bonos por productividad")
            ),
            Job(
                id = "2",
                title = "Técnico de Mantenimiento",
                description = "Mantenimiento preventivo y correctivo de equipos industriales.",
                requirements = listOf("Técnico en mecánica", "Experiencia en equipos industriales", "Disponibilidad para turnos"),
                location = "Callao",
                company = "Industrias XYZ",
                salary = "S/. 1,800 - S/. 2,200",
                jobType = JobType.FULL_TIME,
                experienceLevel = com.operarios360.domain.model.ExperienceLevel.MID_LEVEL,
                category = JobCategory.MAINTENANCE,
                postedDate = System.currentTimeMillis() - 172800000, // 2 días atrás
                employerId = "emp2",
                benefits = listOf("Seguro de vida", "Capacitaciones", "Movilidad")
            ),
            Job(
                id = "3",
                title = "Operador de Montacargas",
                description = "Operación de montacargas para almacén de productos químicos.",
                requirements = listOf("Licencia de montacargas vigente", "Experiencia mínima 1 año", "Conocimientos en seguridad"),
                location = "Ventanilla",
                company = "Logística DEF",
                salary = "S/. 1,400 - S/. 1,600",
                jobType = JobType.FULL_TIME,
                experienceLevel = com.operarios360.domain.model.ExperienceLevel.ENTRY_LEVEL,
                category = JobCategory.TRANSPORTATION,
                postedDate = System.currentTimeMillis() - 259200000, // 3 días atrás
                employerId = "emp3",
                benefits = listOf("Alimentación", "Uniforme", "Seguro complementario")
            )
        )
    }
    
    /**
     * Estado de la pantalla home
     */
    data class HomeState(
        val jobs: List<Job> = emptyList(),
        val featuredJobs: List<Job> = emptyList(),
        val searchText: String = "",
        val selectedCategory: JobCategory? = null,
        val isLoading: Boolean = false,
        val isRefreshing: Boolean = false,
        val error: String? = null,
        val userName: String = "Usuario" // TODO: Obtener del usuario logueado
    )
}
