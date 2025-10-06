package com.example.a1006_kotlinproject_kopapirollo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.a1006_kotlinproject_kopapirollo.ui.theme._1006kotlinprojectkopapirolloTheme
import kotlin.random.Random

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            _1006kotlinprojectkopapirolloTheme {
                App()
            }
        }
    }
}

@Composable
fun App(modifier: Modifier = Modifier) {
    var playerChoice by remember { mutableStateOf("") }
    var computerChoice by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    val bgColor = when (result) {
        "Játékos nyert." -> Color.Green
        "Gép nyert." -> Color.Red
        "Döntetlen." -> Color.Gray
        else -> Color.White
    }

    Column (
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .padding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text("Kő Papír Olló", fontSize = 32.sp)
        Text("Válassz a lehetőségek közül...", fontSize = 24.sp)

        Spacer(modifier = Modifier.height(24.dp))

        Row (horizontalArrangement = Arrangement.spacedBy(17.dp)) {
            Button(onClick = {
                playerChoice = "Kő"
                computerChoice = computerPick()
                result = checkWin(playerChoice, computerChoice)
            }) { Text("Kő") }

            Button(onClick = {
                playerChoice = "Papír"
                computerChoice = computerPick()
                result = checkWin(playerChoice, computerChoice)
            }) { Text("Papír") }

            Button(onClick = {
                playerChoice = "Olló"
                computerChoice = computerPick()
                result = checkWin(playerChoice, computerChoice)
            }) { Text("Olló") }
        }

        Spacer(modifier.height(14.dp))
        Text("Játékos: $playerChoice")
        Text("Gép: $computerChoice")
        Text("Eredmény: $result")


    }

}

fun computerPick() : String {
    val random = Random.nextInt(1,4)

    return when(random) {
        1->"Kő"
        2->"Papír"
        else -> "Olló"
    }
}

fun checkWin(player: String, computer: String) : String {
    var result = ""
    if (player == computer) {
        result = "Döntetlen."
    } else if (
        player == "Kő" && computer == "Papír" ||
        player == "Papír" && computer == "Olló" ||
        player == "Olló" && computer == "Kő")
        result = "Játékos nyert."
    else {
        result = "Gép nyert."
    }

    return result
}

@Preview(showBackground = true)
@Composable
fun Main() {
    _1006kotlinprojectkopapirolloTheme {
        App()
    }
}