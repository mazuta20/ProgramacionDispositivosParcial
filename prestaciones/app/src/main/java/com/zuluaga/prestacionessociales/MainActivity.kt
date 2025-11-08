package com.zuluaga.prestacionessociales

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.zuluaga.prestacionessociales.viewmodel.PrestacionesViewModel
import com.zuluaga.prestacionessociales.ui.prestaciones.PrestacionesScreen
import com.zuluaga.prestacionessociales.ui.theme.PrestacionessocialesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // creamos la ventana
        val Prestaciones = PrestacionesViewModel()

        setContent {
            PrestacionessocialesTheme {
                // pantalla principal
                PrestacionesScreen(Prestaciones)
            }
        }
    }
}
