package com.operarios360.data.datasource

import com.operarios360.domain.model.Job
import kotlinx.coroutines.flow.Flow

interface RemoteDataSource {
    suspend fun fetchJobs(): Flow<List<Job>>
    suspend fun fetchJobDetails(jobId: String): Flow<Job>
}