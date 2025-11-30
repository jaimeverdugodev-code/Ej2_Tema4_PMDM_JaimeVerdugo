package com.example.tiendasdecdiz

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Map
import androidx.compose.material.icons.filled.Sensors
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.tiendasdecdiz.ui.screens.MainScreen
import com.example.tiendasdecdiz.ui.screens.MapScreen
import com.example.tiendasdecdiz.ui.screens.SensorsScreen
import com.example.tiendasdecdiz.ui.theme.TiendasDeCádizTheme

class MainActivity : ComponentActivity() {
    @OptIn(ExperimentalMaterial3Api::class)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TiendasDeCádizTheme {
                val navController = rememberNavController()
                Scaffold(modifier = Modifier.fillMaxSize(),
                    topBar = {
                        TopAppBar(title = { Text(text = "Tiendas de Cádiz") },
                            actions = {
                                IconButton(onClick = { navController.navigate("map") }) {
                                    Icon(Icons.Default.Map, contentDescription = "Mapa")
                                }
                            })
                    },
                    bottomBar = {
                        BottomAppBar {
                            IconButton(onClick = { navController.navigate("sensors") }) {
                                Icon(Icons.Default.Sensors, contentDescription = "Sensores")
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(navController = navController, startDestination = "main", modifier = Modifier.padding(innerPadding)) {
                        composable("main") { MainScreen() }
                        composable("map") { MapScreen() }
                        composable("sensors") { SensorsScreen() }
                    }
                }
            }
        }
    }
}
