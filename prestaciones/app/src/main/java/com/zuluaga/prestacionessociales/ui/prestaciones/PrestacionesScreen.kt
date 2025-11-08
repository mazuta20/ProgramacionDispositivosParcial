package com.zuluaga.prestacionessociales.ui.prestaciones

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.zuluaga.prestacionessociales.viewmodel.PrestacionesViewModel
import java.text.NumberFormat
import java.util.*


@Composable
fun PrestacionesScreen(viewModel: PrestacionesViewModel) {

    val scroll = rememberScrollState()

    // funcion para plata COP
    fun money(v: Double): String {
        return NumberFormat.getCurrencyInstance(Locale("es","CO")).format(v)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(androidx.compose.ui.graphics.Color(0xFFF2F2F2)), // fondo claro
        contentAlignment = Alignment.TopCenter
    ) {

        Column(
            modifier = Modifier
                .fillMaxWidth(0.9f)   // no tan ancha, se ve más centrado y bonito
                .verticalScroll(scroll)
                .padding(top = 20.dp) // un poquito de espacio arriba
        ) {

            Text(
                "Calculadora prestaciones por Dias Trabajados",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = viewModel.salario,
                onValueChange = { viewModel.salario = it },
                label = { Text("ingrese su salario") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(8.dp))

            OutlinedTextField(
                value = viewModel.dias,
                onValueChange = { viewModel.dias = it },
                label = { Text("Ingrese días trabajados") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Checkbox(
                    checked = viewModel.auxilioTrans,
                    onCheckedChange = { viewModel.auxilioTrans = it }
                )
                Text("Auxilio transporte")
            }

            Spacer(Modifier.height(10.dp))

            Row {
                Button(onClick = { viewModel.calcular() }, modifier = Modifier.weight(1f)) {
                    Text("Calcular")
                }
                Spacer(Modifier.width(8.dp))
                Button(onClick = { viewModel.limpiar() }, modifier = Modifier.weight(1f)) {
                    Text("Limpiar")
                }
            }

            if (viewModel.mostrarError) {
                Spacer(Modifier.height(8.dp))
                Text(viewModel.mensajeError, color = MaterialTheme.colorScheme.error)
            }

            if (viewModel.resultado.total > 0) {
                Spacer(Modifier.height(12.dp))
                Text("Prima: ${money(viewModel.resultado.prima)}")
                Text("Cesantias: ${money(viewModel.resultado.cesantias)}")
                Text("Intereses: ${money(viewModel.resultado.interesesCesantias)}")
                Text("Vacaciones: ${money(viewModel.resultado.vacaciones)}")

                Spacer(Modifier.height(6.dp))

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = androidx.compose.ui.graphics.Color(0xFFDFFFD6) // verde suave
                    )
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text("TOTAL: ${money(viewModel.resultado.total)}")
                    }

                }
            }
        }
    }
}
