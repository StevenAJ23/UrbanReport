package com.universidad.urbanreport.presentation.screens.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.universidad.urbanreport.AppContainer
import com.universidad.urbanreport.domain.model.RemotePost
import com.universidad.urbanreport.domain.usecase.GetRemotePostsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

// Jerarquía cerrada de estados de red — requerida por los lineamientos
sealed class RemoteUiState {
    data object Idle : RemoteUiState()
    data object Loading : RemoteUiState()
    data class Success(val posts: List<RemotePost>) : RemoteUiState()
    data class Error(val message: String) : RemoteUiState()
}

class DetailViewModel(
    private val savedStateHandle: SavedStateHandle,
    private val getRemotePostsUseCase: GetRemotePostsUseCase
) : ViewModel() {

    // incidentId blindado en SavedStateHandle para sobrevivir Process Death
    val incidentId: Int = savedStateHandle["incidentId"] ?: 0

    private val _remoteState = MutableStateFlow<RemoteUiState>(RemoteUiState.Idle)
    val remoteState: StateFlow<RemoteUiState> = _remoteState.asStateFlow()

    fun loadRemotePosts() {
        viewModelScope.launch {
            _remoteState.value = RemoteUiState.Loading
            runCatching { getRemotePostsUseCase() }
                .onSuccess { posts -> _remoteState.value = RemoteUiState.Success(posts) }
                .onFailure { e ->
                    _remoteState.value = RemoteUiState.Error(e.message ?: "Error de conexión")
                }
        }
    }

    companion object {
        fun Factory(incidentId: Int, container: AppContainer): ViewModelProvider.Factory =
            viewModelFactory {
                initializer {
                    val ssh = createSavedStateHandle()
                    if (!ssh.contains("incidentId")) ssh["incidentId"] = incidentId
                    DetailViewModel(ssh, container.getRemotePostsUseCase)
                }
            }
    }
}
