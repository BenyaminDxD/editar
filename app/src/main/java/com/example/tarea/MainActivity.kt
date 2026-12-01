package com.example.tarea

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyCalculatorScreen()
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun MyCalculatorScreen() {

    var numero1 by rememberSaveable { mutableStateOf("") }
    var numero2 by rememberSaveable { mutableStateOf("") }
    var resultado by rememberSaveable { mutableStateOf("") }

    fun calcular(operacion: Char) {
        val a = numero1.toDoubleOrNull()
        val b = numero2.toDoubleOrNull()

        resultado = when {
            a == null || b == null -> "Ingrese dos números válidos"
            operacion == '/' && b == 0.0 -> "No se puede dividir entre cero"
            else -> {
                val r = when (operacion) {
                    '+' -> a + b
                    '-' -> a - b
                    '*' -> a * b
                    else -> a / b
                }
                "El resultado es: " + formatear(r)
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize().padding(20.dp)) {

        Spacer(modifier = Modifier.height(50.dp))
        Text(
            "Mi calculadora",
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth(),
            fontSize = 25.sp
        )
        Spacer(modifier = Modifier.height(50.dp))

        TextField(
            value = numero1,
            onValueChange = { numero1 = it },
            label = { Text("Ingrese el primer número") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(5.dp))

        TextField(
            value = numero2,
            onValueChange = { numero2 = it },
            label = { Text("Ingrese el segundo número") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(5.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Button(onClick = { calcular('+') }, modifier = Modifier.weight(1f)) { Text("+") }
            Button(onClick = { calcular('-') }, modifier = Modifier.weight(1f)) { Text("-") }
            Button(onClick = { calcular('*') }, modifier = Modifier.weight(1f)) { Text("*") }
            Button(onClick = { calcular('/') }, modifier = Modifier.weight(1f)) { Text("/") }
        }

        Spacer(modifier = Modifier.height(5.dp))
        Text(resultado, fontSize = 20.sp)
        Spacer(modifier = Modifier.height(5.dp))

        Button(
            onClick = {
                numero1 = ""
                numero2 = ""
                resultado = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Limpiar") }
    }
}

private fun formatear(valor: Double): String =
    if (valor % 1.0 == 0.0) valor.toLong().toString()
    else "%.4f".format(Locale.US, valor).trimEnd('0').trimEnd('.')