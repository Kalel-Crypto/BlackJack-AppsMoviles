package com.example.proyectofinalaplicacionesmoviles

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectofinalaplicacionesmoviles.ui.theme.ProyectoFinalAplicacionesMovilesTheme

data class Partida(
    val resultado: String,
    val puntosJugador: Int,
    val puntosCrupier: Int,
    val fecha: String,
    val cartas: String
)

class ScoresActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ProyectoFinalAplicacionesMovilesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->
                    PantallaScores(
                        modifier = Modifier.padding(paddingValues),
                        regresarClick = { finish() }
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaScores(
    modifier: Modifier = Modifier,
    regresarClick: () -> Unit = {}
) {
    val context = LocalContext.current

    val datos = remember {
        context.getSharedPreferences("ConfiguracionBlackjack", Context.MODE_PRIVATE)
    }

    val historial = datos.getString("historial_partidas", "") ?: ""

    val partidas = remember(historial) {
        if (historial.isEmpty()) {
            emptyList()
        } else {
            historial.split(";")
                .filter { it.isNotEmpty() }
                .map { linea ->
                    val info = linea.split("|")

                    Partida(
                        resultado = info.getOrNull(0) ?: "Partida Terminada",
                        puntosJugador = info.getOrNull(1)?.toIntOrNull() ?: 0,
                        puntosCrupier = info.getOrNull(2)?.toIntOrNull() ?: 0,
                        fecha = info.getOrNull(3) ?: "",
                        cartas = info.getOrNull(4) ?: ""
                    )
                }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFF222222))
            .padding(20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 20.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = regresarClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF4A148C)
                ),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "< Volver",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "Scores",
                color = Color.White,
                fontSize = 24.sp,
                fontWeight = FontWeight.Bold
            )
        }

        if (partidas.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No hay partidas guardadas",
                    color = Color.Gray,
                    fontSize = 18.sp
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(partidas) { partida ->
                    TarjetaScore(partida = partida)
                }
            }
        }
    }
}

@Composable
fun TarjetaScore(partida: Partida) {
    val colorResultado = when (partida.resultado) {
        "Ganaste" -> Color(0xFF1B5E20)
        "Empate" -> Color(0xFFF9A825)
        "Gano Crupier" -> Color(0xFFB71C1C)
        else -> Color(0xFF424242)
    }

    val resultadoTexto = when (partida.resultado) {
        "Ganaste" -> "Victoria"
        "Gano Crupier" -> "Derrota"
        "Empate" -> "Empate"
        else -> partida.resultado
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = colorResultado
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = resultadoTexto,
                    color = Color.White,
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )

                Text(
                    text = partida.fecha,
                    color = Color.White.copy(alpha = 0.85f),
                    fontSize = 12.sp
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(24.dp)
            ) {
                Text(
                    text = "Jugador: ${partida.puntosJugador}",
                    color = Color.White,
                    fontSize = 16.sp
                )

                Text(
                    text = "Crupier: ${partida.puntosCrupier}",
                    color = Color.White,
                    fontSize = 16.sp
                )
            }

            if (partida.cartas.isNotEmpty()) {
                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Mano: ${partida.cartas}",
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPreviaScores() {
    PantallaScores()
}