package com.operarios360.presentation.components

import com.operarios360.domain.model.JobCategory

/**
 * Componente para mostrar y manejar filtros de búsqueda
 */
class SearchFilters {
    
    /**
     * Estado de los filtros de búsqueda
     */
    data class SearchFiltersState(
        val selectedCategories: Set<JobCategory> = emptySet(),
        val selectedLocations: Set<String> = emptySet(),
        val minSalary: Double? = null,
        val maxSalary: Double? = null,
        val isRemoteOnly: Boolean = false,
        val datePostedWithin: DateRange = DateRange.ANY_TIME,
        val jobTypes: Set<com.operarios360.domain.model.JobType> = emptySet(),
        val experienceLevels: Set<com.operarios360.domain.model.ExperienceLevel> = emptySet(),
        val hasActiveFilters: Boolean = false
    )
    
    /**
     * Rangos de fecha para filtro de publicación
     */
    enum class DateRange(val displayName: String, val days: Int?) {
        ANY_TIME("Cualquier momento", null),
        LAST_24_HOURS("Últimas 24 horas", 1),
        LAST_3_DAYS("Últimos 3 días", 3),
        LAST_WEEK("Última semana", 7),
        LAST_2_WEEKS("Últimas 2 semanas", 14),
        LAST_MONTH("Último mes", 30)
    }
    
    /**
     * Rangos de salario predefinidos
     */
    enum class SalaryRange(val displayName: String, val min: Double?, val max: Double?) {
        ANY("Cualquier salario", null, null),
        UNDER_1000("Menos de S/. 1,000", null, 1000.0),
        RANGE_1000_1500("S/. 1,000 - S/. 1,500", 1000.0, 1500.0),
        RANGE_1500_2000("S/. 1,500 - S/. 2,000", 1500.0, 2000.0),
        RANGE_2000_3000("S/. 2,000 - S/. 3,000", 2000.0, 3000.0),
        RANGE_3000_4000("S/. 3,000 - S/. 4,000", 3000.0, 4000.0),
        OVER_4000("Más de S/. 4,000", 4000.0, null)
    }
    
    /**
     * Verifica si hay filtros activos
     */
    fun hasActiveFilters(state: SearchFiltersState): Boolean {
        return state.selectedCategories.isNotEmpty() ||
                state.selectedLocations.isNotEmpty() ||
                state.minSalary != null ||
                state.maxSalary != null ||
                state.isRemoteOnly ||
                state.datePostedWithin != DateRange.ANY_TIME ||
                state.jobTypes.isNotEmpty() ||
                state.experienceLevels.isNotEmpty()
    }
    
    /**
     * Limpia todos los filtros
     */
    fun clearAllFilters(state: SearchFiltersState): SearchFiltersState {
        return SearchFiltersState()
    }
    
    /**
     * Obtiene un resumen de los filtros activos
     */
    fun getFiltersSummary(state: SearchFiltersState): String {
        val activFilters = mutableListOf<String>()
        
        if (state.selectedCategories.isNotEmpty()) {
            activFilters.add("${state.selectedCategories.size} categoría(s)")
        }
        
        if (state.selectedLocations.isNotEmpty()) {
            activFilters.add("${state.selectedLocations.size} ubicación(es)")
        }
        
        if (state.minSalary != null || state.maxSalary != null) {
            activFilters.add("Rango salarial")
        }
        
        if (state.isRemoteOnly) {
            activFilters.add("Solo remotos")
        }
        
        if (state.datePostedWithin != DateRange.ANY_TIME) {
            activFilters.add("Fecha publicación")
        }
        
        if (state.jobTypes.isNotEmpty()) {
            activFilters.add("${state.jobTypes.size} tipo(s) trabajo")
        }
        
        if (state.experienceLevels.isNotEmpty()) {
            activFilters.add("${state.experienceLevels.size} nivel(es) experiencia")
        }
        
        return when {
            activFilters.isEmpty() -> "Sin filtros"
            activFilters.size == 1 -> activFilters.first()
            else -> "${activFilters.size} filtros activos"
        }
    }
    
    /**
     * Obtiene ubicaciones más populares
     */
    fun getPopularLocations(): List<String> {
        return listOf(
            "Lima Centro",
            "San Isidro",
            "Miraflores",
            "Callao",
            "San Juan de Lurigancho",
            "Lima Norte",
            "Lima Sur",
            "Ate",
            "La Victoria",
            "Pueblo Libre",
            "Jesús María",
            "Magdalena",
            "Lince",
            "Breña",
            "Remoto"
        )
    }
    
    /**
     * Formatea el rango salarial para mostrar
     */
    fun formatSalaryRange(min: Double?, max: Double?): String {
        return when {
            min != null && max != null -> "S/. ${min.toInt()} - S/. ${max.toInt()}"
            min != null -> "Desde S/. ${min.toInt()}"
            max != null -> "Hasta S/. ${max.toInt()}"
            else -> "Sin especificar"
        }
    }
}
