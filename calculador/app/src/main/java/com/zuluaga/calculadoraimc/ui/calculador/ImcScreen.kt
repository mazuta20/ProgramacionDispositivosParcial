package com.zuluaga.calculadoraimc.ui.calculador

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel

import com.zuluaga.calculadoraimc.viewmodel.ImcViewModel

@Composable
fun ImcScreen(miViewModel: ImcViewModel = viewModel()) {

    Column(modifier = Modifier.padding(20.dp)) {

        TextField(
            value = miViewModel.peso.value,
            onValueChange = { miViewModel.peso.value = it },
            label = { Text("Peso en kg") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        TextField(
            value = miViewModel.altura.value,
            onValueChange = { miViewModel.altura.value = it },
            label = { Text("Altura en centimetros") }
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = { miViewModel.calcularImc() }) {
            Text("Calcular")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(onClick = { miViewModel.limpiarCampos() }) {
            Text("Borrar")
        }

        if (miViewModel.resultado.value.imc > 0) {
            Spacer(modifier = Modifier.height(20.dp))
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(miViewModel.resultado.value.color))
                    .padding(10.dp)
            ) {
                Text("IMC: " + "%.2f".format(miViewModel.resultado.value.imc))
                Text("su estado es: " + miViewModel.resultado.value.clasificacion)
            }
        }
    }
}
