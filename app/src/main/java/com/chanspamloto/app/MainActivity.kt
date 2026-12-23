package com.chanspamloto.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Purple = Color(0xFF6425A8)
private val LightBg = Color(0xFFF7F5FA)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ChansPamLotoApp()
        }
    }
}

@Composable
fun ChansPamLotoApp() {
    var page by remember { mutableStateOf("home") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LightBg)
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "CHANS PAM LOTO",
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = Purple
            )

            Spacer(Modifier.height(8.dp))

            if (page == "home") {
                Text("Byenveni nan sistèm jesyon bòlèt la")
                Spacer(Modifier.height(30.dp))

                MenuButton("🎟 Vann Tikè") {
                    page = "ticket"
                }
                MenuButton("💰 Peman") {
                    page = "payment"
                }
                MenuButton("↩ Ranbousman") {
                    page = "refund"
                }
                MenuButton("🎯 Tiraj") {
                    page = "draw"
                }
                MenuButton("📋 Istorik") {
                    page = "history"
                }
                MenuButton("📊 Rapò") {
                    page = "report"
                }
            } else {
                Button(
                    onClick = { page = "home" },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple
                    )
                ) {
                    Text("← Retounen nan paj kouvèti")
                }

                Spacer(Modifier.height(20.dp))

                when (page) {
                    "ticket" -> TicketPage()
                    "payment" -> SimplePage("Peman")
                    "refund" -> SimplePage("Ranbousman")
                    "draw" -> SimplePage("Tiraj")
                    "history" -> SimplePage("Istorik")
                    "report" -> SimplePage("Rapò")
                }
            }
        }
    }
}

@Composable
fun MenuButton(title: String, action: () -> Unit) {
    Button(
        onClick = action,
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp)
            .height(58.dp),
        shape = RoundedCornerShape(12.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Purple
        )
    ) {
        Text(title, fontSize = 18.sp)
    }
}

@Composable
fun TicketPage() {
    var draw by remember { mutableStateOf("NY Midi") }
    var game by remember { mutableStateOf("Loto 2 Chif") }
    var number by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "VANN TIKÈ",
            fontSize = 23.sp,
            fontWeight = FontWeight.Bold,
            color = Purple
        )

        Spacer(Modifier.height(20.dp))

        Text("Chwazi tiraj la")

        listOf("NY Midi", "NY Aswè", "Florida", "Georgia").forEach {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                RadioButton(
                    selected = draw == it,
                    onClick = { draw = it }
                )
                Text(it)
            }
        }

        Spacer(Modifier.height(12.dp))

        Text("Chwazi kalite jwèt la")

        listOf(
            "Loto 2 Chif",
            "Loto 3 Chif",
            "Loto 4 Chif",
            "Loto 5 Chif"
        ).forEach {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                RadioButton(
                    selected = game == it,
                    onClick = { game = it }
                )
                Text(it)
            }
        }

        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = number,
            onValueChange = { number = it },
            label = { Text("Antre nimewo a") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Montan an HTG") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        Button(
            onClick = {
                message = if (number.isBlank() || amount.isBlank()) {
                    "Tanpri antre nimewo ak montan an."
                } else {
                    "Nimewo $number ajoute pou $draw."
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Purple
            )
        ) {
            Text("Ajoute nimewo")
        }

        Spacer(Modifier.height(12.dp))

        Text(message, color = Purple)
    }
}

@Composable
fun SimplePage(title: String) {
    Text(
        title,
        fontSize = 23.sp,
        fontWeight = FontWeight.Bold,
        color = Purple
    )

    Spacer(Modifier.height(15.dp))

    Text("Paj $title la ap devlope.")
}
