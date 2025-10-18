package com.ESAN.camila.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.platform.LocalFocusManager

@Composable
fun CalculadoraScreen(onBack: () -> Unit) {
    val focusManager = LocalFocusManager.current

    var edadText by remember { mutableStateOf("") }
    var selectedSize by remember { mutableStateOf("Mediano") }
    var expanded by remember { mutableStateOf(false) }
    var resultadoText by remember { mutableStateOf<String?>(null) }
    var errorText by remember { mutableStateOf<String?>(null) }

    val sizes = listOf("Pequeño", "Mediano", "Grande")

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Calculadora de Edad Canina")
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = edadText,
            onValueChange = { edadText = it },
            label = { Text(text = "Edad del perro (años humanos)") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Dropdown simple usando un botón y DropdownMenu
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text(text = "Tamaño: ")
            TextButton(onClick = { expanded = true }) {
                Text(text = selectedSize)
            }
            DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                sizes.forEach { size ->
                    DropdownMenuItem(text = { Text(text = size) }, onClick = {
                        selectedSize = size
                        expanded = false
                    })
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            // Validar edad como número positivo
            val edad = edadText.toDoubleOrNull()
            if (edad == null || edad <= 0.0) {
                errorText = "Por favor ingresa una edad válida y positiva"
                resultadoText = null
                return@Button
            }

            val factor = when (selectedSize) {
                "Pequeño" -> 5
                "Mediano" -> 6
                "Grande" -> 7
                else -> 6
            }

            val edadPerro = edad * factor
            // Mostrar con 1 decimal si es necesario
            val edadPerroText = String.format("%.1f", edadPerro)
            resultadoText = when (selectedSize) {
                "Pequeño" -> "¡Wow! Tu amigo tiene $edadPerroText años perro — un juguetón con mucho espíritu!"
                "Mediano" -> "¡Genial! Tu perro tiene $edadPerroText años perro — listo para la aventura."
                "Grande" -> "¡Impresionante! Tu gigante tiene $edadPerroText años perro — cuidado con los saltos de alegría."
                else -> "Tu perro tiene $edadPerroText años perro."
            }
            errorText = null
            focusManager.clearFocus()
        }, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Calcular edad perro")
        }

        Spacer(modifier = Modifier.height(12.dp))

        if (errorText != null) {
            Text(text = errorText!!, color = androidx.compose.ui.graphics.Color.Red)
        }

        if (resultadoText != null) {
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = resultadoText!!)
        }

        Spacer(modifier = Modifier.height(24.dp))

        Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Volver al menú principal")
        }

    }
}
