package com.universidad.urbanreport.domain.repository

import com.universidad.urbanreport.domain.model.Incident
import com.universidad.urbanreport.domain.model.RemotePost
import kotlinx.coroutines.flow.Flow

// Contrato puro de dominio — sin dependencias de Android ni de infraestructura
interface IncidentRepository {
    fun getAllIncidents(): Flow<List<Incident>>
    suspend fun getIncidentById(id: Int): Incident?
    suspend fun saveIncident(incident: Incident)
    suspend fun deleteIncident(incident: Incident)
    suspend fun getRemotePosts(): List<RemotePost>
    suspend fun getRemotePostById(id: Int): RemotePost
}
