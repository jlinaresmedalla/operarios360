package com.operarios360.domain.model

/**
 * Modelo de dominio para representar un trabajo
 */
data class Job(
    val id: String,
    val title: String,
    val description: String,
    val requirements: List<String>,
    val location: String,
    val company: String,
    val companyLogoUrl: String? = null,
    val salary: String,
    val salaryRange: SalaryRange? = null,
    val jobType: JobType,
    val experienceLevel: ExperienceLevel,
    val category: JobCategory,
    val postedDate: Long,
    val applicationDeadline: Long? = null,
    val isRemote: Boolean = false,
    val benefits: List<String> = emptyList(),
    val contactEmail: String? = null,
    val contactPhone: String? = null,
    val employerId: String,
    val isActive: Boolean = true,
    val applicationsCount: Int = 0
)

data class SalaryRange(
    val min: Double,
    val max: Double,
    val currency: String = "PEN"
)

enum class JobType {
    FULL_TIME,
    PART_TIME,
    CONTRACT,
    TEMPORARY,
    INTERNSHIP,
    FREELANCE
}

enum class ExperienceLevel {
    ENTRY_LEVEL,
    MID_LEVEL,
    SENIOR_LEVEL,
    EXECUTIVE
}

enum class JobCategory {
    CONSTRUCTION,
    MANUFACTURING,
    MAINTENANCE,
    CLEANING,
    SECURITY,
    TRANSPORTATION,
    AGRICULTURE,
    FOOD_SERVICE,
    RETAIL,
    HEALTHCARE,
    EDUCATION,
    TECHNOLOGY,
    OTHER
}