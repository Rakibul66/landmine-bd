package com.focus.landmine

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.focus.landmine.ui.*
import com.focus.landmine.ui.theme.LandmineTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LandmineTheme {
                LandmineApp()
            }
        }
    }
}

@Composable
fun LandmineApp() {
    val navController = rememberNavController()
    
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = Modifier.fillMaxSize()
    ) {
        composable(Screen.Home.route) {
            HomeScreen(onNavigate = { screen ->
                navController.navigate(screen.route)
            })
        }
        composable(Screen.UnitConverter.route) {
            UnitConverterScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AnaGonda.route) {
            AnaGondaScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.AreaMeasurement.route) {
            AreaMeasurementScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Khatian.route) {
            KhatianScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.Settings.route) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
