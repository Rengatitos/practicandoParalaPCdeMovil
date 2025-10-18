package com.ESAN.camila.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.ESAN.camila.home.HomeScreen
import com.ESAN.camila.auth.CalculadoraScreen
import com.ESAN.camila.auth.CatalogoProdScreen
import com.ESAN.camila.auth.ConversordeDivScreen
import com.ESAN.camila.ui.components.DrawerScaffold

// Rutas significativas
const val ROUTE_HOME = "home"
const val ROUTE_CATALOG = "catalogo_productos"
const val ROUTE_CALCULADORA = "calculadora_edad_canina"
const val ROUTE_CONVERSOR = "conversor_divisas"

// Grafo de navegación principal de la app.
@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = ROUTE_HOME) {
        composable(ROUTE_HOME) {
            DrawerScaffold {
                HomeScreen { route ->
                    // Navega a la ruta especificada por el HomeScreen evitando apilar múltiples instancias
                    navController.navigate(route) {
                        launchSingleTop = true
                    }
                }
            }
        }

        composable(ROUTE_CALCULADORA) {
            DrawerScaffold {
                CalculadoraScreen(onBack = { navController.popBackStack(ROUTE_HOME, false) })
            }
        }

        composable(ROUTE_CATALOG) {
            DrawerScaffold {
                CatalogoProdScreen(onBack = { navController.popBackStack(ROUTE_HOME, false) })
            }
        }

        composable(ROUTE_CONVERSOR) {
            DrawerScaffold {
                ConversordeDivScreen(onBack = { navController.popBackStack(ROUTE_HOME, false) })
            }
        }
    }
}
