package com.universidad.urbanreport.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.universidad.urbanreport.AppContainer
import com.universidad.urbanreport.presentation.screens.catalog.CatalogScreen
import com.universidad.urbanreport.presentation.screens.catalog.CatalogViewModel
import com.universidad.urbanreport.presentation.screens.detail.DetailScreen
import com.universidad.urbanreport.presentation.screens.detail.DetailViewModel
import com.universidad.urbanreport.presentation.screens.register.RegisterScreen
import com.universidad.urbanreport.presentation.screens.register.RegisterViewModel

@Composable
fun AppNavGraph(
    navController: NavHostController,
    container: AppContainer
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Catalog
    ) {
        composable<Screen.Catalog> {
            val viewModel: CatalogViewModel = viewModel(
                factory = CatalogViewModel.Factory(container)
            )
            CatalogScreen(
                viewModel = viewModel,
                onNavigateToRegister = { navController.navigate(Screen.Register) },
                onNavigateToDetail = { id -> navController.navigate(Screen.Detail(id)) }
            )
        }

        composable<Screen.Register> {
            val viewModel: RegisterViewModel = viewModel(
                factory = RegisterViewModel.Factory(container)
            )
            RegisterScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable<Screen.Detail> { backStackEntry ->
            val route: Screen.Detail = backStackEntry.toRoute()
            val viewModel: DetailViewModel = viewModel(
                factory = DetailViewModel.Factory(route.incidentId, container)
            )
            DetailScreen(
                viewModel = viewModel,
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
