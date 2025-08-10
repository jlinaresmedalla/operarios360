package com.operarios360.domain.repository

interface JobRepository {
    suspend fun getJobListings(): List<Job>
    suspend fun getJobDetails(jobId: String): Job?
}