package com.universidad.urbanreport.data.repository

import com.universidad.urbanreport.data.local.dao.IncidentDao
import com.universidad.urbanreport.data.local.entity.IncidentEntity
import com.universidad.urbanreport.data.remote.api.JsonPlaceholderService
import com.universidad.urbanreport.domain.model.Incident
import com.universidad.urbanreport.domain.model.IncidentCategory
import com.universidad.urbanreport.domain.model.IncidentSeverity
import com.universidad.urbanreport.domain.model.RemotePost
import com.universidad.urbanreport.domain.repository.IncidentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class IncidentRepositoryImpl(
    private val dao: IncidentDao,
    private val apiService: JsonPlaceholderService
) : IncidentRepository {

    override fun getAllIncidents(): Flow<List<Incident>> =
        dao.getAllIncidents().map { list -> list.map { it.toDomain() } }

    override suspend fun getIncidentById(id: Int): Incident? =
        dao.getById(id)?.toDomain()

    override suspend fun saveIncident(incident: Incident) =
        dao.insert(incident.toEntity())

    override suspend fun deleteIncident(incident: Incident) =
        dao.delete(incident.toEntity())

    override suspend fun getRemotePosts(): List<RemotePost> =
        apiService.getPosts().map { it.toDomain() }

    override suspend fun getRemotePostById(id: Int): RemotePost =
        apiService.getPostById(id).toDomain()

    // ── Mappers privados ─────────────────────────────────────────────────────

    private fun IncidentEntity.toDomain() = Incident(
        id = id,
        title = title,
        description = description,
        location = location,
        severity = IncidentSeverity.valueOf(severity),
        category = IncidentCategory.valueOf(category),
        reportedAt = reportedAt,
        isSynced = isSynced
    )

    private fun Incident.toEntity() = IncidentEntity(
        id = id,
        title = title,
        description = description,
        location = location,
        severity = severity.name,
        category = category.name,
        reportedAt = reportedAt,
        isSynced = isSynced
    )

    private fun com.universidad.urbanreport.data.remote.dto.PostDto.toDomain() = RemotePost(
        id = id,
        userId = userId,
        title = title,
        body = body
    )
}
