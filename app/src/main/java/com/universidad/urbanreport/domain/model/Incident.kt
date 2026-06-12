package com.universidad.urbanreport.domain.model

data class Incident(
    val id: Int = 0,
    val title: String,
    val description: String,
    val location: String,
    val severity: IncidentSeverity,
    val category: IncidentCategory,
    val reportedAt: Long = System.currentTimeMillis(),
    val isSynced: Boolean = false
)

enum class IncidentSeverity { LOW, MEDIUM, HIGH, CRITICAL }

enum class IncidentCategory {
    ILUMINACION, PAVIMENTO, MOBILIARIO, SENALIZACION, VEGETACION, AGUA, ELECTRICO, OTRO
}
