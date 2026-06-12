package com.universidad.urbanreport.presentation.screens.catalog

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.universidad.urbanreport.AppContainer
import com.universidad.urbanreport.domain.model.Incident
import com.universidad.urbanreport.domain.usecase.GetIncidentsUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class CatalogUiState(
    val incidents: List<Incident> = emptyList(),
    val isLoading: Boolean = true
)

class CatalogViewModel(
    private val getIncidentsUseCase: GetIncidentsUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(CatalogUiState())
    val uiState: StateFlow<CatalogUiState> = _uiState.asStateFlow()

    init {
        observeIncidents()
    }

    private fun observeIncidents() {
        viewModelScope.launch {
            getIncidentsUseCase().collect { incidents ->
                _uiState.update { it.copy(incidents = incidents, isLoading = false) }
            }
        }
    }

    companion object {
        fun Factory(container: AppContainer): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                CatalogViewModel(container.getIncidentsUseCase)
            }
        }
    }
}
