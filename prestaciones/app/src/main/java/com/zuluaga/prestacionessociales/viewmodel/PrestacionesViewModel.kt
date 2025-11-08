package com.zuluaga.prestacionessociales.viewmodel

import androidx.lifecycle.ViewModel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

import androidx.compose.runtime.mutableStateOf
import com.zuluaga.prestacionessociales.model.PrestacionesResult

class PrestacionesViewModel : ViewModel() {

    var salario by mutableStateOf("")

    var dias by mutableStateOf("")

    var auxilioTrans by mutableStateOf(false)

    var resultado by mutableStateOf(PrestacionesResult())
        private set

    var mostrarError by mutableStateOf(false)
    var mensajeError by mutableStateOf("")

    companion object {
        const val SALARIO_MINIMO = 1300000.0
        const val AUXILIO = 162000.0
        const val DIAS_ANO = 360
    }

    fun calcular() {

        if (salario.isBlank() || dias.isBlank()) {
            mostrarError = true
            mensajeError = "Por favor llene todos los campos"
            return
        }

        val salarios = salario.toDoubleOrNull()
        val diast = dias.toIntOrNull()

        // validar conversion y rangos
        if (salarios == null || salarios <= 0) {
            mostrarError = true
            mensajeError = "Salario no valido"
            return
        }

        if (diast == null || diast < 1 || diast > DIAS_ANO) {
            mostrarError = true
            mensajeError = "Días no incorrectos (1 a 365)"
            return
        }

        // ver si aplica auxilio
        val Auxilios = salarios <= (SALARIO_MINIMO * 2) && auxilioTrans

        // calculos (fórmulas)
        val prima = (salarios * diast) / DIAS_ANO
        val cesantias = if (Auxilios) {
            ((salarios + AUXILIO) * diast) / DIAS_ANO
        } else {
            (salarios * diast) / DIAS_ANO
        }
        val intereses = (cesantias * diast * 0.12) / DIAS_ANO
        val vacaciones = (salarios * diast) / 720
        val total = prima + cesantias + intereses + vacaciones

        // guardar resultado
        resultado = PrestacionesResult(
            prima = prima,
            cesantias = cesantias,
            interesesCesantias = intereses,
            vacaciones = vacaciones,
            total = total
        )

        mostrarError = false
    }

    fun limpiar() {
        salario = ""
        dias = ""
        auxilioTrans = false
        resultado = PrestacionesResult()
        mostrarError = false
        mensajeError = ""
    }
}
