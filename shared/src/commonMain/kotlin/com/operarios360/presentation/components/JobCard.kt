package com.operarios360.presentation.components

import com.operarios360.domain.model.Job
import com.operarios360.domain.model.JobType

/**
 * Componente para mostrar una tarjeta de trabajo
 */
class JobCard {
    
    /**
     * Datos de la tarjeta de trabajo
     */
    data class JobCardState(
        val job: Job,
        val isFavorite: Boolean = false,
        val isApplied: Boolean = false,
        val showFullDescription: Boolean = false
    )
    
    /**
     * Eventos de la tarjeta de trabajo
     */
    interface JobCardEvents {
        fun onJobClick(job: Job)
        fun onFavoriteClick(job: Job)
        fun onApplyClick(job: Job)
        fun onShareClick(job: Job)
    }
    
    /**
     * Formatea el tipo de trabajo para mostrar
     */
    fun formatJobType(jobType: JobType): String {
        return when (jobType) {
            JobType.FULL_TIME -> "Tiempo Completo"
            JobType.PART_TIME -> "Medio Tiempo"
            JobType.CONTRACT -> "Por Contrato"
            JobType.TEMPORARY -> "Temporal"
            JobType.INTERNSHIP -> "Prácticas"
            JobType.FREELANCE -> "Freelance"
        }
    }
    
    /**
     * Formatea la fecha de publicación
     */
    fun formatPostedDate(postedDate: Long): String {
        val currentTime = System.currentTimeMillis()
        val timeDifference = currentTime - postedDate
        
        val days = timeDifference / (1000 * 60 * 60 * 24)
        val hours = timeDifference / (1000 * 60 * 60)
        val minutes = timeDifference / (1000 * 60)
        
        return when {
            days > 0 -> "Hace ${days}d"
            hours > 0 -> "Hace ${hours}h"
            minutes > 0 -> "Hace ${minutes}m"
            else -> "Ahora"
        }
    }
    
    /**
     * Trunca la descripción si es muy larga
     */
    fun truncateDescription(description: String, maxLength: Int = 100): String {
        return if (description.length > maxLength) {
            description.take(maxLength) + "..."
        } else {
            description
        }
    }
}
