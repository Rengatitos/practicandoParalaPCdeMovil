package com.ESAN.camila.auth

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.ImeAction
import java.util.Locale

@Composable
fun ConversordeDivScreen(onBack: () -> Unit) {
    // Tasa fija
    val tasa = 3.80

    var montoText by remember { mutableStateOf("") }
    var selectedConversion by remember { mutableStateOf("USD a PEN") }
    var resultadoText by remember { mutableStateOf<String?>(null) }
    var errorText by remember { mutableStateOf<String?>(null) }

    val conversions = listOf("USD a PEN", "PEN a USD")

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp),
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Conversor de Divisas")
        Spacer(modifier = Modifier.height(12.dp))

        OutlinedTextField(
            value = montoText,
            onValueChange = { montoText = it },
            label = { Text(text = "Monto a convertir") },
            modifier = Modifier.fillMaxWidth(),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = ImeAction.Done)
        )

        Spacer(modifier = Modifier.height(12.dp))

        // Radio buttons para el tipo de conversión
        Column {
            conversions.forEach { option ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = (selectedConversion == option), onClick = { selectedConversion = option })
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = option)
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(onClick = {
            val monto = montoText.toDoubleOrNull()
            if (monto == null || monto <= 0.0) {
                errorText = "Por favor ingresa un monto válido y positivo"
                resultadoText = null
                return@Button
            }

            val resultado = when (selectedConversion) {
                "USD a PEN" -> monto * tasa
                "PEN a USD" -> monto / tasa
                else -> monto
            }

            // Formatear a 2 decimales usando Locale.US
            val resultadoFormateado = String.format(Locale.US, "%.2f", resultado)

            resultadoText = when (selectedConversion) {
                "USD a PEN" -> "${'$'}${monto} USD = S/ $resultadoFormateado"
                "PEN a USD" -> "S/ ${monto} PEN = ${'$'} $resultadoFormateado"
                else -> resultadoFormateado
            }

            errorText = null
        }, modifier = Modifier.fillMaxWidth()) {
            Text(text = "Convertir")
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
