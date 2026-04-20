package com.example.miaplicacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge

// IMPORTS IMPORTANTES
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.tooling.preview.Preview

import com.example.miaplicacion.ui.theme.MiAplicacionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiAplicacionTheme {
                MiAplicacion()
            }
        }
    }
}

@Composable
fun MiAplicacion() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Curso de Android",
                style = MaterialTheme.typography.titleLarge
            )
            Text(
                text = "ITMA II paps!!",
                color = Color.Blue
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        Text(text = "Esta es una descripción de lo que estamos aprendiendo hoy")

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = { },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Comenzar ahora")
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPrevia() {
    MiAplicacionTheme {
        MiAplicacion()
    }
}