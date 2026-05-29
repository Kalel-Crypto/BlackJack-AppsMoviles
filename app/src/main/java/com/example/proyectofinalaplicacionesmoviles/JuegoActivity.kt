package com.example.proyectofinalaplicacionesmoviles

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.proyectofinalaplicacionesmoviles.ui.theme.ProyectoFinalAplicacionesMovilesTheme
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

data class Carta(
    val numero: String,
    val palo: String
) {
    val roja: Boolean = palo == "♦" || palo == "♥"
}

class JuegoActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            ProyectoFinalAplicacionesMovilesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { paddingValues ->
                    PantallaJuego(
                        modifier = Modifier.padding(paddingValues),
                        volverClick = { finish() }
                    )
                }
            }
        }
    }
}

@Composable
fun PantallaJuego(
    modifier: Modifier = Modifier,
    volverClick: () -> Unit = {}
) {
    val context = LocalContext.current

    val datos = remember {
        context.getSharedPreferences("ConfiguracionBlackjack", Context.MODE_PRIVATE)
    }

    val meta = remember {
        datos.getInt("meta_puntos", 21)
    }

    val tema = remember {
        datos.getString("tema_color", "Morado") ?: "Morado"
    }

    val colorBoton = when (tema) {
        "Gris" -> Color(0xFF455A64)
        "Guinda" -> Color(0xFF880E4F)
        "Morado" -> Color(0xFF880E4F)
        else -> Color(0xFF6A1B9A)
    }

    val dorado = Color(0xFFFFD700)
    val rojo = Color(0xFFB71C1C)
    val verde = Color(0xFF014421)
    val verdeOscuro = Color(0xFF001A10)
    val crema = Color(0xFFFFF8E1)

    var mazo by remember { mutableStateOf(mutableListOf<Carta>()) }
    var manoJugador by remember { mutableStateOf(listOf<Carta>()) }
    var manoCasa by remember { mutableStateOf(listOf<Carta>()) }
    var termino by remember { mutableStateOf(false) }
    var mensaje by remember { mutableStateOf("") }

    fun contarPuntos(cartas: List<Carta>): Int {
        var puntos = 0
        var ases = 0

        for (carta in cartas) {
            when (carta.numero) {
                "A" -> {
                    puntos += 11
                    ases++
                }

                "J", "Q", "K" -> puntos += 10
                else -> puntos += carta.numero.toInt()
            }
        }

        while (puntos > meta && ases > 0) {
            puntos -= 10
            ases--
        }

        return puntos
    }

    val puntosJugador = contarPuntos(manoJugador)
    val puntosCasa = contarPuntos(manoCasa)

    fun nuevaPartida() {
        val palos = listOf("♦", "♥", "♣", "♠")
        val numeros = listOf("A", "2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K")

        val nuevoMazo = mutableListOf<Carta>()

        for (palo in palos) {
            for (numero in numeros) {
                nuevoMazo.add(Carta(numero, palo))
            }
        }

        val cartasJugador = mutableListOf<Carta>()
        val cartasCasa = mutableListOf<Carta>()

        repeat(2) {
            if (nuevoMazo.isNotEmpty()) {
                cartasJugador.add(nuevoMazo.removeAt(Random.nextInt(nuevoMazo.size)))
            }

            if (nuevoMazo.isNotEmpty()) {
                cartasCasa.add(nuevoMazo.removeAt(Random.nextInt(nuevoMazo.size)))
            }
        }

        mazo = nuevoMazo
        manoJugador = cartasJugador
        manoCasa = cartasCasa
        termino = false
        mensaje = ""
    }

    LaunchedEffect(Unit) {
        nuevaPartida()
    }

    fun guardarPartida(
        resultado: String,
        puntosJugador: Int,
        puntosCasa: Int
    ) {
        val fecha = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(Date())
        val cartasTexto = manoJugador.joinToString(", ") { "${it.numero}${it.palo}" }

        val historial = datos.getString("historial_partidas", "") ?: ""
        val registro = "$resultado|$puntosJugador|$puntosCasa|$fecha|$cartasTexto;"

        datos.edit()
            .putString("historial_partidas", registro + historial)
            .apply()
    }

    fun terminarPartida(
        sePlanto: Boolean,
        cartasFinalesJugador: List<Carta> = manoJugador
    ) {
        val mazoNuevo = mazo.toMutableList()
        val cartasFinalesCasa = manoCasa.toMutableList()

        val puntosFinalesJugador = contarPuntos(cartasFinalesJugador)

        if (sePlanto && puntosFinalesJugador <= meta) {
            while (contarPuntos(cartasFinalesCasa) < 17 && mazoNuevo.isNotEmpty()) {
                cartasFinalesCasa.add(mazoNuevo.removeAt(Random.nextInt(mazoNuevo.size)))
            }
        }

        val puntosFinalesCasa = contarPuntos(cartasFinalesCasa)

        mazo = mazoNuevo
        manoJugador = cartasFinalesJugador
        manoCasa = cartasFinalesCasa

        val resultado = when {
            puntosFinalesJugador > meta -> "Gano Crupier"
            puntosFinalesCasa > meta -> "Ganaste"
            puntosFinalesJugador > puntosFinalesCasa -> "Ganaste"
            puntosFinalesCasa > puntosFinalesJugador -> "Gano Crupier"
            else -> "Empate"
        }

        mensaje = resultado
        termino = true

        guardarPartida(
            resultado = resultado,
            puntosJugador = puntosFinalesJugador,
            puntosCasa = puntosFinalesCasa
        )
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        verdeOscuro,
                        verde,
                        verdeOscuro
                    )
                )
            )
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Button(
                onClick = volverClick,
                colors = ButtonDefaults.buttonColors(containerColor = colorBoton),
                shape = RoundedCornerShape(50)
            ) {
                Text("<- Volver", color = crema)
            }

            Text(
                text = "BLACKJACK $meta",
                color = dorado,
                fontSize = 21.sp,
                fontWeight = FontWeight.Bold
            )

            Button(
                onClick = { nuevaPartida() },
                colors = ButtonDefaults.buttonColors(containerColor = colorBoton),
                shape = RoundedCornerShape(50)
            ) {
                Text(
                    text = "Reiniciar",
                    color = crema,
                    fontWeight = FontWeight.Medium
                )
            }
        }

        AreaCartas(
            titulo = "Crupier / Banca",
            puntos = if (termino) "$puntosCasa puntos" else "Cartas ocultas",
            dorado = dorado
        ) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(manoCasa.size) { i ->
                    val carta = manoCasa[i]

                    if (!termino && i > 0) {
                        CartaTapada()
                    } else {
                        CartaVista(carta = carta)
                    }
                }
            }
        }

        if (termino) {
            Box(
                modifier = Modifier
                    .background(
                        color = when (mensaje) {
                            "Ganaste" -> Color(0xFF1B5E20)
                            "Empate" -> Color(0xFF795548)
                            else -> rojo
                        },
                        shape = RoundedCornerShape(18.dp)
                    )
                    .border(
                        width = 2.dp,
                        color = dorado,
                        shape = RoundedCornerShape(18.dp)
                    )
                    .padding(horizontal = 28.dp, vertical = 14.dp)
            ) {
                Text(
                    text = mensaje.uppercase(),
                    color = crema,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        } else {
            Text(
                text = "Buena suerte",
                color = crema,
                fontSize = 16.sp,
                fontWeight = FontWeight.Medium
            )
        }

        AreaCartas(
            titulo = "Tu mano",
            puntos = "$puntosJugador puntos",
            dorado = dorado
        ) {
            LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                items(manoJugador) { carta ->
                    CartaVista(carta = carta)
                }
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Button(
                onClick = {
                    if (!termino && mazo.isNotEmpty()) {
                        val nuevoMazo = mazo.toMutableList()
                        val nuevaMano = manoJugador.toMutableList()

                        nuevaMano.add(
                            nuevoMazo.removeAt(Random.nextInt(nuevoMazo.size))
                        )

                        mazo = nuevoMazo
                        manoJugador = nuevaMano

                        if (contarPuntos(nuevaMano) > meta) {
                            terminarPartida(
                                sePlanto = false,
                                cartasFinalesJugador = nuevaMano
                            )
                        }
                    }
                },
                enabled = !termino,
                colors = ButtonDefaults.buttonColors(
                    containerColor = rojo,
                    disabledContainerColor = Color.DarkGray
                ),
                modifier = Modifier
                    .weight(1f)
                    .height(58.dp),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text(
                    text = "Tomar",
                    color = crema,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }

            Button(
                onClick = {
                    if (!termino) {
                        terminarPartida(sePlanto = true)
                    }
                },
                enabled = !termino,
                colors = ButtonDefaults.buttonColors(
                    containerColor = dorado,
                    disabledContainerColor = Color.DarkGray
                ),
                modifier = Modifier
                    .weight(1f)
                    .height(58.dp),
                shape = RoundedCornerShape(18.dp)
            ) {
                Text(
                    text = "Plantarse",
                    color = Color(0xFF1B1B1B),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun AreaCartas(
    titulo: String,
    puntos: String,
    dorado: Color,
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
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = titulo,
            color = dorado,
            fontSize = 19.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = puntos,
            color = Color(0xFFFFF8E1),
            fontSize = 16.sp
        )

        Spacer(modifier = Modifier.height(12.dp))

        contenido()
    }
}

@Composable
fun CartaVista(carta: Carta) {
    val colorCarta = if (carta.roja) Color(0xFFC62828) else Color(0xFF111111)

    Box(
        modifier = Modifier
            .size(width = 78.dp, height = 115.dp)
            .background(
                color = Color(0xFFFFFDF5),
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 2.dp,
                color = Color(0xFFFFD700),
                shape = RoundedCornerShape(12.dp)
            )
            .padding(8.dp)
    ) {
        Text(
            text = carta.numero,
            color = colorCarta,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.TopStart)
        )

        Text(
            text = carta.palo,
            color = colorCarta,
            fontSize = 34.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.Center)
        )

        Text(
            text = carta.numero,
            color = colorCarta,
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.align(Alignment.BottomEnd)
        )
    }
}

@Composable
fun CartaTapada() {
    Box(
        modifier = Modifier
            .size(width = 78.dp, height = 115.dp)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFB71C1C),
                        Color(0xFF4A0000)
                    )
                ),
                shape = RoundedCornerShape(12.dp)
            )
            .border(
                width = 2.dp,
                color = Color(0xFFFFD700),
                shape = RoundedCornerShape(12.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "♠",
            color = Color(0xFFFFD700),
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Preview(showBackground = true)
@Composable
fun PantallaJuegoPreview() {
    PantallaJuego()
}