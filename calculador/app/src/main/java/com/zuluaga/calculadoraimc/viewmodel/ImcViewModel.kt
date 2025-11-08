package com.zuluaga.calculadoraimc.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.zuluaga.calculadoraimc.model.ImcResult

class ImcViewModel : ViewModel() {

    var peso = mutableStateOf("")
    var altura = mutableStateOf("")
    var resultado = mutableStateOf(ImcResult())

    fun limpiarCampos() {
        peso.value = ""
        altura.value = ""
        resultado.value = ImcResult()
    }

    fun calcularImc() {

        if (peso.value.isBlank() || altura.value.isBlank()) {
            return
        }

        val pesoKg = peso.value.toDoubleOrNull()
        val alturaCen = altura.value.toDoubleOrNull()

        if (pesoKg == null || alturaCen == null) {
            return
        }

        val alturaMetros = alturaCen / 100
        val imcCalc = pesoKg / (alturaMetros * alturaMetros)

        val (clasif, color) = when {
            imcCalc < 18.5 -> "Bajo peso" to 0xFFBBDEFB
            imcCalc < 24.9 -> "Peso normal" to 0xFFC8E6C9
            imcCalc < 29.9 -> "Sobrepeso" to 0xFFFFF9C4
            else -> "Obeso" to 0xFFFFCDD2
        }

        resultado.value = ImcResult(
            imc = imcCalc,
            clasificacion = clasif,
            color = color
        )
    }
}
