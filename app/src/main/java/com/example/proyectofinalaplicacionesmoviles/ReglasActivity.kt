package com.example.proyectofinalaplicacionesmoviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class ReglasActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->
                PantallaReglas(
                    modifier = Modifier.padding(paddingValues),
                    regresarClick = { finish() }
                )
            }
        }
    }
}

@Composable
fun PantallaReglas(
    modifier: Modifier = Modifier,
    regresarClick: () -> Unit = {}
) {
    val scroll = rememberScrollState()

    val dorado = Color(0xFFFFD700)
    val crema = Color(0xFFFFF8E1)
    val rojo = Color(0xFFB71C1C)
    val verdeFondo = Color(0xFF001A10)
    val verdeMesa = Color(0xFF014421)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        verdeFondo,
                        verdeMesa,
                        verdeFondo
                    )
                )
            )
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
                    containerColor = Color(0xFF263238)
                ),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "< Volver",
                    color = crema,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "Reglas",
                color = dorado,
                fontSize = 28.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
                .verticalScroll(scroll),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            CuadroReglas(
                titulo = "BlackJack",
                dorado = dorado,
                crema = crema
            ) {
                TextoRegla("1. El juego consiste en obtener cartas que sumen 21 o el valor establecido sin pasarse.")
                TextoRegla("2. Al inicio del juego se reparten 2 cartas a cada jugador.")
                TextoRegla("3. Las cartas numericas otorgan su mismo valor en puntos.")
                TextoRegla("4. Las cartas J, Q y K tienen un valor de 10 puntos.")
                TextoRegla("5. El AS puede valer 1 u 11, segun convenga al jugador.")
            }

            CuadroReglas(
                titulo = "Jugador",
                dorado = dorado,
                crema = crema
            ) {
                TextoRegla("1. En cada turno el jugador puede tomar una carta nueva.")
                TextoRegla("2. El jugador tambien puede plantarse y conservar su mano actual.")
                TextoRegla("3. Si el jugador se pasa del valor meta, pierde automaticamente.")
                TextoRegla("4. Si no se pasa, gana quien tenga el valor mas cercano a la meta.")
            }

            CuadroReglas(
                titulo = "Crupier",
                dorado = dorado,
                crema = crema
            ) {
                TextoRegla("1. El crupier representa a la banca.")
                TextoRegla("2. El crupier recibe cartas al inicio de la partida.")
                TextoRegla("3. Algunas cartas del crupier permanecen ocultas durante el juego.")
                TextoRegla("4. Cuando el jugador se planta, el crupier revela sus cartas.")
            }

            CuadroReglas(
                titulo = "Condiciones de victoria",
                dorado = dorado,
                crema = crema
            ) {
                TextoRegla("1. Gana el jugador si logra acercarse mas al valor meta que el crupier.")
                TextoRegla("2. Gana el crupier si el jugador se pasa del valor meta.")
                TextoRegla("3. Si ambos tienen el mismo puntaje, la partida termina en empate.")
            }

            Button(
                onClick = regresarClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = rojo
                ),
                shape = RoundedCornerShape(18.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(bottom = 4.dp)
            ) {
                Text(
                    text = "Regresar al menu",
                    color = crema,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun CuadroReglas(
    titulo: String,
    dorado: Color,
    crema: Color,
    contenido: @Composable ColumnScope.() -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xAA001A10),
                shape = RoundedCornerShape(22.dp)
            )
            .border(
                width = 1.dp,
                color = dorado,
                shape = RoundedCornerShape(22.dp)
            )
            .padding(18.dp)
    ) {
        Text(
            text = titulo,
            color = dorado,
            fontSize = 21.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(12.dp))

        contenido()
    }
}

@Composable
fun TextoRegla(texto: String) {
    Text(
        text = texto,
        color = Color(0xFFFFF8E1),
        fontSize = 16.sp,
        lineHeight = 22.sp,
        modifier = Modifier.padding(bottom = 8.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun VistaPreviaReglas() {
    PantallaReglas()
}