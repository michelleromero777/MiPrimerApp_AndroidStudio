package com.example.miprimeraapp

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
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.miprimeraapp3.ui.theme.MiPrimeraApp3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MiPrimeraAppTheme {
                MiAplicacion()
            }
        }
    }
}

@Composable
fun MiAplicacion () {
    // Aqui dentro va todo el diseño
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(50.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "Curso Android", style = MaterialTheme.typography.titleLarge)
            Text(text = "ITMA II", color = Color.Blue)
        }
        Spacer(modifier = Modifier.height(20.dp))
        Text(text = "Esto es una descripcion de lo que estamos aprendiendo hoy :)")
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = { /*Aqui va la logica*/ },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(text = "Empezar ahora")
        }
    }

}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun VistaPrevia () {
    MiAplicacion()
}