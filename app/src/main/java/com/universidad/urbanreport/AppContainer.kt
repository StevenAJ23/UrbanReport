package com.universidad.urbanreport

import android.content.Context
import com.universidad.urbanreport.data.local.database.AppDatabase
import com.universidad.urbanreport.data.remote.RetrofitClient
import com.universidad.urbanreport.data.repository.IncidentRepositoryImpl
import com.universidad.urbanreport.domain.repository.IncidentRepository
import com.universidad.urbanreport.domain.usecase.GetIncidentsUseCase
import com.universidad.urbanreport.domain.usecase.GetRemotePostsUseCase
import com.universidad.urbanreport.domain.usecase.SaveIncidentUseCase

// Service locator manual — reemplazable por Hilt en la Fase 2
class AppContainer(context: Context) {

    private val database = AppDatabase.getInstance(context)
    private val incidentDao = database.incidentDao()
    private val apiService = RetrofitClient.jsonPlaceholderService

    private val repository: IncidentRepository =
        IncidentRepositoryImpl(incidentDao, apiService)

    val getIncidentsUseCase = GetIncidentsUseCase(repository)
    val saveIncidentUseCase = SaveIncidentUseCase(repository)
    val getRemotePostsUseCase = GetRemotePostsUseCase(repository)
}
