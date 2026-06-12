package com.universidad.urbanreport.domain.usecase

import com.universidad.urbanreport.domain.model.RemotePost
import com.universidad.urbanreport.domain.repository.IncidentRepository

class GetRemotePostsUseCase(private val repository: IncidentRepository) {
    suspend operator fun invoke(): List<RemotePost> = repository.getRemotePosts()
}
