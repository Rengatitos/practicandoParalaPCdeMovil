package com.ESAN.camila

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ESAN.camila.navigation.AppNavGraph
import com.ESAN.camila.ui.theme.CamilaTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CamilaTheme {
                // Lanza el grafo de navegación principal que contiene la pantalla Home como startDestination
                AppNavGraph()
            }
        }
    }
}
