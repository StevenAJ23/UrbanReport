package com.universidad.urbanreport.presentation.screens.register

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.universidad.urbanreport.AppContainer
import com.universidad.urbanreport.domain.model.Incident
import com.universidad.urbanreport.domain.model.IncidentCategory
import com.universidad.urbanreport.domain.model.IncidentSeverity
import com.universidad.urbanreport.domain.usecase.SaveIncidentUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class RegisterUiState(
    val title: String = "",
    val description: String = "",
    val location: String = "",
    val severity: IncidentSeverity = IncidentSeverity.MEDIUM,
    val category: IncidentCategory = IncidentCategory.OTRO,
    val titleError: String? = null,
    val descriptionError: String? = null,
    val locationError: String? = null,
    val isSaved: Boolean = false
)

class RegisterViewModel(
    private val savedStateHandle: SavedStateHandle,
    private val saveIncidentUseCase: SaveIncidentUseCase
) : ViewModel() {

    // SavedStateHandle blinda los campos ante rotación de pantalla y Process Death
    private val _uiState = MutableStateFlow(
        RegisterUiState(
            title = savedStateHandle["title"] ?: "",
            description = savedStateHandle["description"] ?: "",
            location = savedStateHandle["location"] ?: ""
        )
    )
    val uiState: StateFlow<RegisterUiState> = _uiState.asStateFlow()

    fun onTitleChange(value: String) {
        savedStateHandle["title"] = value
        _uiState.update { it.copy(title = value, titleError = null) }
    }

    fun onDescriptionChange(value: String) {
        savedStateHandle["description"] = value
        _uiState.update { it.copy(description = value, descriptionError = null) }
    }

    fun onLocationChange(value: String) {
        savedStateHandle["location"] = value
        _uiState.update { it.copy(location = value, locationError = null) }
    }

    fun onSeverityChange(value: IncidentSeverity) {
        _uiState.update { it.copy(severity = value) }
    }

    fun onCategoryChange(value: IncidentCategory) {
        _uiState.update { it.copy(category = value) }
    }

    fun onSubmit() {
        val state = _uiState.value
        var hasErrors = false

        if (state.title.isBlank()) {
            _uiState.update { it.copy(titleError = "El título es obligatorio") }
            hasErrors = true
        }
        if (state.description.isBlank()) {
            _uiState.update { it.copy(descriptionError = "La descripción es obligatoria") }
            hasErrors = true
        }
        if (state.location.isBlank()) {
            _uiState.update { it.copy(locationError = "La ubicación es obligatoria") }
            hasErrors = true
        }
        if (hasErrors) return

        viewModelScope.launch {
            saveIncidentUseCase(
                Incident(
                    title = state.title.trim(),
                    description = state.description.trim(),
                    location = state.location.trim(),
                    severity = state.severity,
                    category = state.category
                )
            )
            _uiState.update { it.copy(isSaved = true) }
        }
    }

    companion object {
        fun Factory(container: AppContainer): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val ssh = createSavedStateHandle()
                RegisterViewModel(ssh, container.saveIncidentUseCase)
            }
        }
    }
}
