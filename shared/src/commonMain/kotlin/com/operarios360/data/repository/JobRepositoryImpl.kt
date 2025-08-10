package com.operarios360.data.repository

import com.operarios360.domain.model.Job
import com.operarios360.domain.repository.JobRepository
import com.operarios360.data.datasource.RemoteDataSource

class JobRepositoryImpl(private val remoteDataSource: RemoteDataSource) : JobRepository {

    override suspend fun getJobListings(): List<Job> {
        return remoteDataSource.fetchJobListings()
    }

    override suspend fun getJobDetails(jobId: String): Job? {
        return remoteDataSource.fetchJobDetails(jobId)
    }
}