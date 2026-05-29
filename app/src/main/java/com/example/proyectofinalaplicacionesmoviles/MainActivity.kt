package com.example.proyectofinalaplicacionesmoviles

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.proyectofinalaplicacionesmoviles.ui.theme.ProyectoFinalAplicacionesMovilesTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ProyectoFinalAplicacionesMovilesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->

                    MenuPrincipal(
                        modifier = Modifier.padding(paddingValues),

                        jugarClick = {
                            val intent = Intent(this, JuegoActivity::class.java)
                            startActivity(intent)
                        },

                        scoresClick = {
                            val intent = Intent(this, ScoresActivity::class.java)
                            startActivity(intent)
                        },

                        reglasClick = {
                            val intent = Intent(this, ReglasActivity::class.java)
                            startActivity(intent)
                        },

                        ajustesClick = {
                            val intent = Intent(this, AjustesActivity::class.java)
                            startActivity(intent)
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun MenuPrincipal(
    modifier: Modifier = Modifier,
    jugarClick: () -> Unit = {},
    scoresClick: () -> Unit = {},
    reglasClick: () -> Unit = {},
    ajustesClick: () -> Unit = {}
) {

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFF002B1A),
                        Color(0xFF014421),
                        Color(0xFF001A10)
                    )
                )
            )
            .padding(24.dp),

        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {

        Column(
            modifier = Modifier.padding(top = 50.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "♥ BLACKJACK ♣",
                color = Color(0xFFFFD700),
                fontSize = 38.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "¿Tendras suerte o habilidad?",
                color = Color(0xFFE53935),
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Las cartas, ¿estaran a tu favor o en contra?",
                color = Color(0xFFE8D8A8),
                fontSize = 15.sp
            )
        }

        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            BotonMenu(
                texto = "Jugar ▶",
                colorBoton = Color(0xFFB71C1C),
                onClick = jugarClick
            )

            BotonMenu(
                texto = "Puntajes 📇",
                colorBoton = Color(0xFF1B5E20),
                onClick = scoresClick
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {

                BotonMenu(
                    texto = "Reglas 📖",
                    colorBoton = Color(0xFF263238),
                    modifier = Modifier.weight(1f),
                    onClick = reglasClick
                )

                BotonMenu(
                    texto = "Ajustes ⚙",
                    colorBoton = Color(0xFF4E342E),
                    modifier = Modifier.weight(1f),
                    onClick = ajustesClick
                )
            }
        }

        Text(
            text = "♠ 21 ♣",
            color = Color(0xFFFFD700),
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 20.dp)
        )
    }
}

@Composable
fun BotonMenu(
    texto: String,
    colorBoton: Color,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {

    Button(
        onClick = onClick,

        colors = ButtonDefaults.buttonColors(
            containerColor = colorBoton
        ),

        shape = RoundedCornerShape(18.dp),

        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = 8.dp,
            pressedElevation = 3.dp
        ),

        modifier = modifier
            .fillMaxWidth()
            .height(60.dp)
    ) {

        Text(
            text = texto,
            color = Color(0xFFFFF8E1),
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun VistaPrevia() {
    ProyectoFinalAplicacionesMovilesTheme {
        MenuPrincipal()
    }
}