package com.universidad.urbanreport.domain.usecase

import com.universidad.urbanreport.domain.model.Incident
import com.universidad.urbanreport.domain.repository.IncidentRepository
import kotlinx.coroutines.flow.Flow

class GetIncidentsUseCase(private val repository: IncidentRepository) {
    operator fun invoke(): Flow<List<Incident>> = repository.getAllIncidents()
}
