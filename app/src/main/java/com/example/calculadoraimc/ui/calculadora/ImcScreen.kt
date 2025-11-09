package com.example.calculadoraimc.ui.calculadora

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.calculadoraimc.viewmodel.ImcViewModel

@Composable
fun ImcScreen(imcViewModel: ImcViewModel = viewModel()) {

    val pesoInput = imcViewModel.pesoInput.value
    val alturaInput = imcViewModel.alturaInput.value
    val resultado = imcViewModel.resultadoImc.value

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F5F5)),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .padding(horizontal = 24.dp, vertical = 16.dp)
                .fillMaxWidth(0.9f),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp),
            shape = RoundedCornerShape(20.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = "Calculadora de IMC",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF37474F)
                )

                Spacer(modifier = Modifier.height(24.dp))

                OutlinedTextField(
                    value = pesoInput,
                    onValueChange = { nuevo ->
                        if (nuevo.all { it.isDigit() || it == '.' }) {
                            imcViewModel.pesoInput.value = nuevo
                        }
                    },
                    label = { Text("Peso (kg)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(16.dp))

                OutlinedTextField(
                    value = alturaInput,
                    onValueChange = { nuevo ->
                        if (nuevo.all { it.isDigit() }) {
                            imcViewModel.alturaInput.value = nuevo
                        }
                    },
                    label = { Text("Altura (cm)") },
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(modifier = Modifier.height(24.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Button(
                        onClick = { imcViewModel.obtenerImc() },
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF81C784)),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text("Calcular", color = Color.White)
                    }

                    Spacer(modifier = Modifier.width(16.dp))

                    OutlinedButton(
                        onClick = { imcViewModel.reiniciarCampos() },
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFF388E3C)),
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                    ) {
                        Text("Reiniciar")
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))

                if (resultado.imc > 0 || resultado.clasificacion.isNotBlank()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(resultado.color), shape = RoundedCornerShape(14.dp))
                            .padding(18.dp)
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            if (resultado.imc > 0) {
                                Text(
                                    text = "Tu IMC es: ${resultado.imc}",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp
                                )
                            }
                            Text(
                                text = "Clasificación: ${resultado.clasificacion}",
                                color = Color(0xFF263238),
                                fontSize = 16.sp
                            )
                        }
                    }
                }
            }
        }
    }
}
