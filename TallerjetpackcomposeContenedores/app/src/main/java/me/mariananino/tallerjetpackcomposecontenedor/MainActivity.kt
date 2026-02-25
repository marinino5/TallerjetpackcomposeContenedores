package me.mariananino.jetpackcomposecontenedores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import org.intellij.lang.annotations.JdkConstants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ContentScreen()
            Taller()

        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ContentScreen(){

    Column (
        modifier = Modifier
            .background(Color.Gray)
            .padding(12.dp)
            .fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally

    ){
        Row (
            modifier = Modifier
                .background(Color.Magenta)
                .padding(18.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween

        ){
            Text(
                text ="Inicio",
                modifier = Modifier.background(Color.Red).padding(8.dp))
            Text(
                text ="Perfil",
                modifier = Modifier.background(Color.Green).padding(8.dp))
            Text(
                text ="Configuracion",
                modifier = Modifier.background(Color.Yellow).padding(8.dp))
        }


        Text(
            text ="Inicio",
            modifier = Modifier.background(Color.Blue).padding(8.dp))
        Text(
            text ="Perfil",
            modifier = Modifier.background(Color.Cyan).padding(8.dp))
        Text(
            text ="Configuracion",
            modifier = Modifier.background(Color.DarkGray).padding(8.dp))
    }

}

@Preview(showSystemUi = true)
@Composable
fun Taller() {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Icon(
            imageVector = Icons.Filled.CheckCircle,
            contentDescription = "All tasks completed",
            modifier = Modifier.size(180.dp),
            tint = Color(0xFF2ECC71) // verde
        )

        Text(
            text = "All tasks completed",
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 24.dp, bottom = 8.dp)
        )

        Text(
            text = "Nice work!",
            fontSize = 16.sp
        )
    }
}

@Preview(showSystemUi = true)
@Composable
fun TallerParte2() {

    val c1 = Color(0xFFEADDFF)
    val c2 = Color(0xFFD0BCFF)
    val c3 = Color(0xFFB69DF8)
    val c4 = Color(0xFFF6EDFF)

    Column(modifier = Modifier.fillMaxSize()) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Cuadrante(
                titulo = "Text composable",
                descripcion = "Displays text and follows the recommended Material Design guidelines.",
                color = c1,
                modifier = Modifier.weight(1f)
            )

            Cuadrante(
                titulo = "Image composable",
                descripcion = "Creates a composable that lays out and draws a given Painter class object.",
                color = c2,
                modifier = Modifier.weight(1f)
            )
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {
            Cuadrante(
                titulo = "Row composable",
                descripcion = "A layout composable that places its children in a horizontal sequence.",
                color = c3,
                modifier = Modifier.weight(1f)
            )

            Cuadrante(
                titulo = "Column composable",
                descripcion = "A layout composable that places its children in a vertical sequence.",
                color = c4,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun Cuadrante(
    titulo: String,
    descripcion: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .fillMaxHeight()
            .background(color)
            .padding(16.dp)

    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = titulo,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                textAlign = TextAlign.Center
            )

            Text(
                text = descripcion,
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Justify
            )
        }
    }
}
