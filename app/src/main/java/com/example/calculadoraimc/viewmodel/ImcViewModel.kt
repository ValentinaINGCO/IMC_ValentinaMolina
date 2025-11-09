package com.example.calculadoraimc.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.calculadoraimc.model.ImcResult

class ImcViewModel : ViewModel() {

    var pesoInput = mutableStateOf("")
    var alturaInput = mutableStateOf("")
    var resultadoImc = mutableStateOf(ImcResult())

    fun obtenerImc() {
        val pesoTexto = pesoInput.value.trim()
        val alturaTexto = alturaInput.value.trim()

        if (pesoTexto.isEmpty() || alturaTexto.isEmpty()) {
            resultadoImc.value = ImcResult(
                imc = 0.0,
                clasificacion = "Por favor completa todos los campos",
                color = 0xFFFFCDD2
            )
            return
        }

        val peso = pesoTexto.toDoubleOrNull()
        val altura = alturaTexto.toDoubleOrNull()

        if (peso == null || altura == null || altura <= 0) {
            resultadoImc.value = ImcResult(
                imc = 0.0,
                clasificacion = "Los valores ingresados no son válidos",
                color = 0xFFFFCDD2
            )
            return
        }

        val alturaEnMetros = altura / 100
        val imc = peso / (alturaEnMetros * alturaEnMetros)

        val clasificacion: String
        val color: Long

        when {
            imc < 18.5 -> {
                clasificacion = "Bajo peso"
                color = 0xFFBBDEFB
            }
            imc < 25.0 -> {
                clasificacion = "Peso saludable"
                color = 0xFFC8E6C9
            }
            imc < 30.0 -> {
                clasificacion = "Sobrepeso"
                color = 0xFFFFF9C4
            }
            else -> {
                clasificacion = "Obesidad"
                color = 0xFFFFCDD2
            }
        }

        resultadoImc.value = ImcResult(
            imc = String.format("%.2f", imc).toDouble(),
            clasificacion = clasificacion,
            color = color
        )
    }

    fun reiniciarCampos() {
        pesoInput.value = ""
        alturaInput.value = ""
        resultadoImc.value = ImcResult()
    }
}
