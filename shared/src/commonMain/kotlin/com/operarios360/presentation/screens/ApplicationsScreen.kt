package com.operarios360.presentation.screens

import com.operarios360.domain.model.Job
import com.operarios360.domain.model.JobCategory
import com.operarios360.domain.model.JobType
import com.operarios360.domain.model.ExperienceLevel
import com.operarios360.presentation.navigation.Navigator
import com.operarios360.presentation.navigation.Screen

/**
 * Pantalla de aplicaciones del usuario a trabajos
 */
class ApplicationsScreen(private val navigator: Navigator) {
    
    private var _state = ApplicationsState()
    val state: ApplicationsState get() = _state
    
    /**
     * Inicializa la pantalla de aplicaciones
     */
    fun initialize() {
        loadApplications()
    }
    
    /**
     * Refresca la lista de aplicaciones
     */
    fun onRefresh() {
        _state = _state.copy(isRefreshing = true)
        loadApplications()
    }
    
    /**
     * Navega al detalle de un trabajo
     */
    fun onJobClick(application: JobApplication) {
        navigator.navigateTo(Screen.JobDetail.createRoute(application.job.id))
    }
    
    /**
     * Filtra aplicaciones por estado
     */
    fun onStatusFilter(status: ApplicationStatus?) {
        _state = _state.copy(selectedStatus = status)
        filterApplications()
    }
    
    /**
     * Ordena las aplicaciones
     */
    fun onSortChange(sortBy: SortOption) {
        _state = _state.copy(sortBy = sortBy)
        sortApplications()
    }
    
    /**
     * Busca en aplicaciones
     */
    fun onSearchInApplications(searchText: String) {
        _state = _state.copy(searchText = searchText)
        searchApplications()
    }
    
    /**
     * Retira una aplicación
     */
    fun onWithdrawApplication(application: JobApplication) {
        if (application.status == ApplicationStatus.PENDING) {
            _state = _state.copy(
                applicationToWithdraw = application,
                showWithdrawDialog = true
            )
        }
    }
    
    /**
     * Confirma retirar aplicación
     */
    fun onConfirmWithdraw() {
        val application = _state.applicationToWithdraw ?: return
        _state = _state.copy(isLoading = true)
        
        try {
            // TODO: Implementar retiro real
            val updatedApplications = _state.applications.map { app ->
                if (app.id == application.id) {
                    app.copy(status = ApplicationStatus.WITHDRAWN)
                } else {
                    app
                }
            }
            
            _state = _state.copy(
                applications = updatedApplications,
                isLoading = false,
                showWithdrawDialog = false,
                applicationToWithdraw = null,
                successMessage = "Aplicación retirada exitosamente"
            )
            
            filterApplications()
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                error = "Error al retirar aplicación"
            )
        }
    }
    
    /**
     * Cancela retirar aplicación
     */
    fun onCancelWithdraw() {
        _state = _state.copy(
            showWithdrawDialog = false,
            applicationToWithdraw = null
        )
    }
    
    /**
     * Ve detalles de la aplicación
     */
    fun onViewApplicationDetails(application: JobApplication) {
        _state = _state.copy(selectedApplication = application)
        // TODO: Navegar a pantalla de detalles de aplicación
    }
    
    /**
     * Contacta al empleador sobre una aplicación
     */
    fun onContactEmployer(application: JobApplication) {
        // TODO: Implementar contacto con empleador
        val job = application.job
        if (!job.contactEmail.isNullOrBlank()) {
            // Abrir cliente de email
        } else if (!job.contactPhone.isNullOrBlank()) {
            // Abrir marcador
        }
    }
    
    /**
     * Navega de vuelta
     */
    fun onBackClick() {
        navigator.navigateBack()
    }
    
    /**
     * Carga las aplicaciones del usuario
     */
    private fun loadApplications() {
        _state = _state.copy(isLoading = true, error = null)
        
        try {
            // TODO: Cargar desde repositorio real
            val applications = getMockApplications()
            _state = _state.copy(
                applications = applications,
                filteredApplications = applications,
                isLoading = false,
                isRefreshing = false
            )
        } catch (e: Exception) {
            _state = _state.copy(
                isLoading = false,
                isRefreshing = false,
                error = "Error al cargar aplicaciones"
            )
        }
    }
    
    /**
     * Filtra aplicaciones por estado
     */
    private fun filterApplications() {
        val filtered = if (_state.selectedStatus != null) {
            _state.applications.filter { it.status == _state.selectedStatus }
        } else {
            _state.applications
        }
        
        _state = _state.copy(filteredApplications = filtered)
        searchApplications()
    }
    
    /**
     * Busca en las aplicaciones
     */
    private fun searchApplications() {
        val searchText = _state.searchText
        val filtered = if (searchText.isBlank()) {
            _state.filteredApplications
        } else {
            _state.filteredApplications.filter { application ->
                application.job.title.contains(searchText, ignoreCase = true) ||
                application.job.company.contains(searchText, ignoreCase = true) ||
                application.job.location.contains(searchText, ignoreCase = true)
            }
        }
        
        _state = _state.copy(filteredApplications = filtered)
    }
    
    /**
     * Ordena las aplicaciones
     */
    private fun sortApplications() {
        val sorted = when (_state.sortBy) {
            SortOption.APPLICATION_DATE -> _state.filteredApplications.sortedByDescending { it.appliedDate }
            SortOption.JOB_POSTED_DATE -> _state.filteredApplications.sortedByDescending { it.job.postedDate }
            SortOption.STATUS -> _state.filteredApplications.sortedBy { it.status.ordinal }
            SortOption.COMPANY_NAME -> _state.filteredApplications.sortedBy { it.job.company }
            SortOption.SALARY -> _state.filteredApplications.sortedByDescending { extractSalaryForSort(it.job.salary) }
        }
        
        _state = _state.copy(filteredApplications = sorted)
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
     * Obtiene aplicaciones mock
     */
    private fun getMockApplications(): List<JobApplication> {
        return listOf(
            JobApplication(
                id = "app1",
                job = Job(
                    id = "job1",
                    title = "Soldador Industrial",
                    description = "Soldadura de estructuras metálicas para proyecto industrial.",
                    requirements = listOf("Certificación soldadura", "Experiencia 3+ años"),
                    location = "San Juan de Lurigancho",
                    company = "MetalPro SAC",
                    salary = "S/. 2,000 - S/. 2,500",
                    jobType = JobType.FULL_TIME,
                    experienceLevel = ExperienceLevel.MID_LEVEL,
                    category = JobCategory.MANUFACTURING,
                    postedDate = System.currentTimeMillis() - 604800000, // 7 días atrás
                    employerId = "emp1"
                ),
                appliedDate = System.currentTimeMillis() - 345600000, // 4 días atrás
                status = ApplicationStatus.PENDING,
                coverLetter = "Estimado equipo de reclutamiento, tengo 5 años de experiencia en soldadura...",
                lastUpdated = System.currentTimeMillis() - 345600000
            ),
            JobApplication(
                id = "app2",
                job = Job(
                    id = "job2",
                    title = "Técnico de Mantenimiento",
                    description = "Mantenimiento preventivo de equipos industriales.",
                    requirements = listOf("Técnico mecánico", "Experiencia industrial"),
                    location = "Callao",
                    company = "Industrias XYZ",
                    salary = "S/. 1,800 - S/. 2,200",
                    jobType = JobType.FULL_TIME,
                    experienceLevel = ExperienceLevel.MID_LEVEL,
                    category = JobCategory.MAINTENANCE,
                    postedDate = System.currentTimeMillis() - 864000000, // 10 días atrás
                    employerId = "emp2"
                ),
                appliedDate = System.currentTimeMillis() - 518400000, // 6 días atrás
                status = ApplicationStatus.REVIEWED,
                coverLetter = "Mi experiencia en mantenimiento industrial me permite...",
                lastUpdated = System.currentTimeMillis() - 172800000, // 2 días atrás
                employerFeedback = "Perfil interesante, revisando candidatos similares."
            ),
            JobApplication(
                id = "app3",
                job = Job(
                    id = "job3",
                    title = "Operador de Montacargas",
                    description = "Operación de montacargas en almacén logístico.",
                    requirements = listOf("Licencia vigente", "Experiencia 1+ año"),
                    location = "Ventanilla",
                    company = "Logística DEF",
                    salary = "S/. 1,400 - S/. 1,600",
                    jobType = JobType.FULL_TIME,
                    experienceLevel = ExperienceLevel.ENTRY_LEVEL,
                    category = JobCategory.TRANSPORTATION,
                    postedDate = System.currentTimeMillis() - 1209600000, // 14 días atrás
                    employerId = "emp3"
                ),
                appliedDate = System.currentTimeMillis() - 864000000, // 10 días atrás
                status = ApplicationStatus.ACCEPTED,
                coverLetter = "Cuento con licencia vigente y experiencia comprobable...",
                lastUpdated = System.currentTimeMillis() - 259200000, // 3 días atrás
                employerFeedback = "¡Felicitaciones! Te hemos seleccionado para entrevista.",
                interviewDate = System.currentTimeMillis() + 172800000 // En 2 días
            ),
            JobApplication(
                id = "app4",
                job = Job(
                    id = "job4",
                    title = "Auxiliar de Limpieza",
                    description = "Limpieza de oficinas en centro empresarial.",
                    requirements = listOf("Experiencia básica", "Disponibilidad nocturna"),
                    location = "San Isidro",
                    company = "Clean Corp",
                    salary = "S/. 1,000 - S/. 1,200",
                    jobType = JobType.PART_TIME,
                    experienceLevel = ExperienceLevel.ENTRY_LEVEL,
                    category = JobCategory.CLEANING,
                    postedDate = System.currentTimeMillis() - 1555200000, // 18 días atrás
                    employerId = "emp4"
                ),
                appliedDate = System.currentTimeMillis() - 1209600000, // 14 días atrás
                status = ApplicationStatus.REJECTED,
                coverLetter = "Estoy disponible para trabajar en horario nocturno...",
                lastUpdated = System.currentTimeMillis() - 691200000, // 8 días atrás
                employerFeedback = "Agradecemos tu interés, pero hemos seleccionado otro candidato."
            )
        )
    }
    
    /**
     * Estados de aplicación
     */
    enum class ApplicationStatus(val displayName: String) {
        PENDING("Pendiente"),
        REVIEWED("Revisada"),
        ACCEPTED("Aceptada"),
        REJECTED("Rechazada"),
        WITHDRAWN("Retirada")
    }
    
    /**
     * Opciones de ordenamiento
     */
    enum class SortOption(val displayName: String) {
        APPLICATION_DATE("Fecha aplicación"),
        JOB_POSTED_DATE("Fecha publicación"),
        STATUS("Estado"),
        COMPANY_NAME("Empresa"),
        SALARY("Salario")
    }
    
    /**
     * Aplicación a un trabajo
     */
    data class JobApplication(
        val id: String,
        val job: Job,
        val appliedDate: Long,
        val status: ApplicationStatus,
        val coverLetter: String? = null,
        val lastUpdated: Long,
        val employerFeedback: String? = null,
        val interviewDate: Long? = null,
        val notes: String? = null
    )
    
    /**
     * Estado de la pantalla de aplicaciones
     */
    data class ApplicationsState(
        val applications: List<JobApplication> = emptyList(),
        val filteredApplications: List<JobApplication> = emptyList(),
        val selectedStatus: ApplicationStatus? = null,
        val sortBy: SortOption = SortOption.APPLICATION_DATE,
        val searchText: String = "",
        val selectedApplication: JobApplication? = null,
        val applicationToWithdraw: JobApplication? = null,
        val isLoading: Boolean = false,
        val isRefreshing: Boolean = false,
        val error: String? = null,
        val successMessage: String? = null,
        val showWithdrawDialog: Boolean = false
    )
}
