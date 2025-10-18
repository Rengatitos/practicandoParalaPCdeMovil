package com.ESAN.camila.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview
import com.ESAN.camila.ui.theme.CamilaTheme
import com.ESAN.camila.navigation.ROUTE_CALCULADORA
import com.ESAN.camila.navigation.ROUTE_CATALOG
import com.ESAN.camila.navigation.ROUTE_CONVERSOR

// Composable que muestra tres botones principales en la pantalla de inicio.
// Ahora recibe una lambda onNavigate(route) para realizar la navegación, evitando
// la dependencia directa de androidx.navigation en este archivo.
@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Button(
            onClick = { onNavigate(ROUTE_CALCULADORA) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Calculadora de edad canina")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onNavigate(ROUTE_CATALOG) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Catalogo de productos")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = { onNavigate(ROUTE_CONVERSOR) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Conversor de divisas")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun HomeScreenPreview() {
    CamilaTheme {
        HomeScreen(onNavigate = {})
    }
}
