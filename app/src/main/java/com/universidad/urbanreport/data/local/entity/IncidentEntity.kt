package com.universidad.urbanreport.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "incidents")
data class IncidentEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val location: String,
    val severity: String,
    val category: String,
    val reportedAt: Long,
    val isSynced: Boolean = false
)
