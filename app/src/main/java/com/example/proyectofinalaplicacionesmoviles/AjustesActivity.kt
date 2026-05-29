package com.example.proyectofinalaplicacionesmoviles

import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class AjustesActivity : ComponentActivity() {

    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        sharedPreferences = getSharedPreferences("ConfiguracionBlackjack", Context.MODE_PRIVATE)

        setContent {
            var metaPuntos by remember { mutableStateOf(sharedPreferences.getInt("meta_puntos", 21)) }
            var temaColor by remember { mutableStateOf(sharedPreferences.getString("tema_color", "Morado") ?: "Morado") }

            Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                AjustesScreen(
                    modifier = Modifier.padding(innerPadding),
                    metaPuntos = metaPuntos,
                    temaColor = temaColor,
                    onMetaChange = { nuevaMeta ->
                        metaPuntos = nuevaMeta
                        sharedPreferences.edit().putInt("meta_puntos", nuevaMeta).apply()
                    },
                    onTemaChange = { nuevoTema ->
                        temaColor = nuevoTema
                        sharedPreferences.edit().putString("tema_color", nuevoTema).apply()
                    },
                    onVolverClick = { finish() }
                )
            }
        }
    }
}

@Composable
fun AjustesScreen(
    modifier: Modifier = Modifier,
    metaPuntos: Int,
    temaColor: String,
    onMetaChange: (Int) -> Unit,
    onTemaChange: (String) -> Unit,
    onVolverClick: () -> Unit
) {
    val colorDorado = Color(0xFFFFD700)
    val colorCrema = Color(0xFFFFF8E1)
    val colorVerdeOscuro = Color(0xFF001A10)
    val colorVerdeMesa = Color(0xFF014421)
    val colorRojoCasino = Color(0xFFB71C1C)

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        colorVerdeOscuro,
                        colorVerdeMesa,
                        colorVerdeOscuro
                    )
                )
            )
            .padding(24.dp)
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 28.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Button(
                onClick = onVolverClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF263238)
                ),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "< Volver",
                    color = colorCrema,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(modifier = Modifier.width(16.dp))

            Text(
                text = "Configuracion",
                color = colorDorado,
                fontSize = 26.sp,
                fontWeight = FontWeight.Bold
            )
        }

        AjustesCard(
            titulo = "Valor meta del juego",
            colorDorado = colorDorado,
            colorCrema = colorCrema
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                listOf(11, 21, 25).forEach { puntos ->
                    OpcionPuntos(
                        puntos = puntos,
                        seleccionado = metaPuntos == puntos,
                        colorDorado = colorDorado,
                        colorCrema = colorCrema,
                        onClick = { onMetaChange(puntos) },
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        AjustesCard(
            titulo = "Paleta de colores",
            colorDorado = colorDorado,
            colorCrema = colorCrema
        ) {
            val opcionesTemas = listOf(
                "Morado" to Color(0xFF6A1B9A),
                "Gris" to Color(0xFF455A64),
                "Guinda" to Color(0xFF880E4F)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                opcionesTemas.forEach { (nombreTema, colorMuestra) ->
                    OpcionTema(
                        nombreTema = nombreTema,
                        colorMuestra = colorMuestra,
                        seleccionado = temaColor == nombreTema,
                        colorDorado = colorDorado,
                        colorCrema = colorCrema,
                        onClick = { onTemaChange(nombreTema) }
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = onVolverClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = colorRojoCasino
            ),
            shape = RoundedCornerShape(18.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(58.dp)
        ) {
            Text(
                text = "Guardar y volver",
                color = colorCrema,
                fontSize = 17.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun AjustesCard(
    titulo: String,
    colorDorado: Color,
    colorCrema: Color,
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
                color = colorDorado,
                shape = RoundedCornerShape(22.dp)
            )
            .padding(18.dp)
    ) {
        Text(
            text = titulo,
            color = colorDorado,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(14.dp))

        contenido()
    }
}

@Composable
fun OpcionPuntos(
    puntos: Int,
    seleccionado: Boolean,
    colorDorado: Color,
    colorCrema: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .height(54.dp)
            .background(
                color = if (seleccionado) colorDorado else Color(0xFF263238),
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = if (seleccionado) 2.dp else 1.dp,
                color = if (seleccionado) colorCrema else Color(0xFF546E7A),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "$puntos pts",
            color = if (seleccionado) Color(0xFF1B1B1B) else colorCrema,
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp
        )
    }
}

@Composable
fun OpcionTema(
    nombreTema: String,
    colorMuestra: Color,
    seleccionado: Boolean,
    colorDorado: Color,
    colorCrema: Color,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(62.dp)
            .background(
                color = Color(0xFF263238),
                shape = RoundedCornerShape(16.dp)
            )
            .border(
                width = if (seleccionado) 2.dp else 1.dp,
                color = if (seleccionado) colorDorado else Color(0xFF546E7A),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable { onClick() }
            .padding(horizontal = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(32.dp)
                .background(
                    color = colorMuestra,
                    shape = RoundedCornerShape(50)
                )
                .border(
                    width = 1.dp,
                    color = colorCrema,
                    shape = RoundedCornerShape(50)
                )
        )

        Spacer(modifier = Modifier.width(16.dp))

        Text(
            text = "Tema $nombreTema",
            color = colorCrema,
            fontSize = 16.sp,
            fontWeight = if (seleccionado) FontWeight.Bold else FontWeight.Normal
        )

        Spacer(modifier = Modifier.weight(1f))

        if (seleccionado) {
            Text(
                text = "Activo",
                color = colorDorado,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AjustesPreview() {
    AjustesScreen(
        metaPuntos = 21,
        temaColor = "Morado",
        onMetaChange = {},
        onTemaChange = {},
        onVolverClick = {}
    )
}