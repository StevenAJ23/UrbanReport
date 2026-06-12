package com.universidad.urbanreport.domain.usecase

import com.universidad.urbanreport.domain.model.Incident
import com.universidad.urbanreport.domain.repository.IncidentRepository

class SaveIncidentUseCase(private val repository: IncidentRepository) {
    suspend operator fun invoke(incident: Incident) = repository.saveIncident(incident)
}
