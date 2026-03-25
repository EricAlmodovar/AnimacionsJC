package com.example.animacionsjc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColor
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Usamos el MaterialTheme por defecto para evitar errores de importación de tu tema local
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TascaAnimacionsScreen()
                }
            }
        }
    }
}

@Composable
fun TascaAnimacionsScreen() {
    // Estado para controlar la visibilidad del bloque de animaciones
    var mostrarAnimaciones by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        // 1. Un botón animado que permita mostrar y ocultar la parte de animaciones
        Button(onClick = { mostrarAnimaciones = !mostrarAnimaciones }) {
            Text(if (mostrarAnimaciones) "Ocultar Animaciones" else "Mostrar Animaciones")
        }

        Spacer(modifier = Modifier.height(32.dp))

        // AnimatedVisibility se encarga de animar la aparición y desaparición
        AnimatedVisibility(visible = mostrarAnimaciones) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(48.dp)
            ) {
                // 2. Círculo con mi nombre rotando y cambiando de color
                CercleRotatoriAmbColor(nom = "Eric Almodovar")

                // 3. Animación con movimiento de traslación
                AnimacioTranslacio()
            }
        }
    }
}

@Composable
fun CercleRotatoriAmbColor(nom: String) {
    // Creamos una transición infinita
    val transicioInfinita = rememberInfiniteTransition(label = "transicioInfinita")

    // Animación de rotación (0 a 360 grados)
    val rotacio by transicioInfinita.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 3000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart // Reinicia cuando llega a 360
        ),
        label = "animacioRotacio"
    )

    // Animación de color (Blanco a Negro)
    val colorFons by transicioInfinita.animateColor(
        initialValue = Color.White,
        targetValue = Color.Black,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2000, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse // Va y vuelve (Blanco -> Negro -> Blanco)
        ),
        label = "animacioColor"
    )

    // Detalle extra: cambiamos el color del texto para que se pueda leer cuando el fondo es oscuro
    val colorText = Color.Black

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(150.dp)
            .rotate(rotacio) // Aplicamos la rotación
            .clip(CircleShape) // Le damos forma redonda
            .background(colorFons) // Aplicamos el color de fondo animado
            .border(2.dp, Color.Gray, CircleShape) // Borde gris para verlo bien sobre fondo blanco
    ) {
        Text(
            text = nom,
            color = colorText,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun AnimacioTranslacio() {
    // Estado para saber a qué lado está el objeto
    var mogutADreta by remember { mutableStateOf(false) }

    // Animamos la posición (offset) en el eje X (horizontal)
    val desplacamentX by animateDpAsState(
        targetValue = if (mogutADreta) 100.dp else (-100).dp,
        animationSpec = tween(durationMillis = 1000, easing = FastOutSlowInEasing),
        label = "animacioTranslacio"
    )

    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Clica el cuadrado para transladarlo")
        Spacer(modifier = Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .offset(x = desplacamentX) // Aplicamos la traslación aquí
                .size(60.dp)
                .background(Color.Blue, RoundedCornerShape(8.dp))
                .clickable { mogutADreta = !mogutADreta } // Cambiamos el estado al hacer clic
        )
    }
}