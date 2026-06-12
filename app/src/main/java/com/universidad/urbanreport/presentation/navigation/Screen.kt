package com.universidad.urbanreport.presentation.navigation

import kotlinx.serialization.Serializable

// Rutas de navegación fuertemente tipadas con @Serializable (Navigation Compose 2.8+)
sealed interface Screen {

    @Serializable
    data object Catalog : Screen

    @Serializable
    data object Register : Screen

    @Serializable
    data class Detail(val incidentId: Int) : Screen
}
