package com.universidad.urbanreport

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.universidad.urbanreport.presentation.navigation.AppNavGraph
import com.universidad.urbanreport.presentation.theme.UrbanReportTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val container = (application as UrbanReportApp).container

        setContent {
            UrbanReportTheme {
                val navController = rememberNavController()
                AppNavGraph(
                    navController = navController,
                    container = container
                )
            }
        }
    }
}
