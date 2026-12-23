
package com.chanspamloto.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
    var page by remember { mutableStateOf("cover") }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LightBg)
                .padding(18.dp)
        ) {
            if (page != "cover") {
                Button(
                    onClick = { page = "menu" },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple
                    )
                ) {
                    Text("← Retounen nan meni")
                }
            }

            when (page) {
                "cover" -> CoverPage {
                    page = "menu"
                }

                "menu" -> MenuPage { selected ->
                    page = selected
                }

                "sales" -> SalesPage()
                "payment" -> SimplePage(
                    "Peman",
                    "Eskane tikè kliyan an pou verifye peman."
                )

                "refund" -> SimplePage(
                    "Ranbousman",
                    "Antre kòd tikè a pou kòmanse ranbousman."
                )

                "draws" -> SimplePage(
                    "Tiraj",
                    "Rezilta tiraj yo ap parèt nan seksyon sa a."
                )

                "history" -> SimplePage(
                    "Istorik",
                    "Lis tikè ak tranzaksyon yo ap parèt isit la."
                )

                "reports" -> SimplePage(
                    "Rapò",
                    "Rapò lavant ak peman yo ap parèt isit la."
                )
            }
        }
    }
}

@Composable
fun CoverPage(onEnter: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            "CHANS PAM LOTO",
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Purple
        )

        Spacer(Modifier.height(12.dp))

        Text(
            "Sistèm jesyon bòlèt la",
            fontSize = 18.sp,
            color = Color.DarkGray
        )

        Spacer(Modifier.height(45.dp))

        Button(
            onClick = onEnter,
            modifier = Modifier
                .fillMaxWidth()
                .height(60.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Purple
            ),
            shape = RoundedCornerShape(14.dp)
        ) {
            Text("ANTRE NAN APLIKASYON AN", fontSize = 17.sp)
        }
    }
}

@Composable
fun MenuPage(onSelect: (String) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            "CHANS PAM LOTO",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Purple
        )

        Text("Byenveni nan sistèm jesyon bòlèt la")

        Spacer(Modifier.height(25.dp))

        MenuButton("🎟 Vann Tikè") { onSelect("sales") }
        MenuButton("💰 Peman") { onSelect("payment") }
        MenuButton("↩ Ranbousman") { onSelect("refund") }
        MenuButton("🎯 Tiraj") { onSelect("draws") }
        MenuButton("📋 Istorik") { onSelect("history") }
        MenuButton("📊 Rapò") { onSelect("reports") }
    }
}

@Composable
fun MenuButton(title: String, onClick: () -> Unit) {
    Button(
        onClick = onClick,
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
fun SalesPage() {
    var draw by remember { mutableStateOf("NY Midi") }
    var game by remember { mutableStateOf("Loto 2 Chif") }
    var number by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var tickets by remember { mutableStateOf(listOf<String>()) }

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Text(
            "VANN TIKÈ",
            fontSize = 25.sp,
            fontWeight = FontWeight.Bold,
            color = Purple
        )

        Spacer(Modifier.height(12.dp))

        Text("Tiraj")
        OutlinedTextField(
            value = draw,
            onValueChange = { draw = it },
            label = { Text("Non tiraj la") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        Text("Kalite jwèt")
        OutlinedTextField(
            value = game,
            onValueChange = { game = it },
            label = { Text("Kalite jwèt") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = number,
            onValueChange = { number = it },
            label = { Text("Nimewo pou jwe") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = amount,
            onValueChange = { amount = it },
            label = { Text("Montan HTG") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))

        Button(
            onClick = {
                if (number.isNotBlank() &&
                    amount.toDoubleOrNull() != null &&
                    amount.toDouble() > 0
                ) {
                    tickets = tickets + "$draw | $game | $number | $amount HTG"
                    number = ""
                    amount = ""
                    message = "Nimewo ajoute nan lis la."
                } else {
                    message = "Tanpri verifye nimewo ak montan an."
                }
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Purple
            )
        ) {
            Text("AJOUTE NAN TIKÈ")
        }

        Text(message, color = Purple)

        Spacer(Modifier.height(12.dp))

        Text(
            "Nimewo ki ajoute yo: ${tickets.size}",
            fontWeight = FontWeight.Bold
        )

        LazyColumn {
            items(tickets) { ticket ->
                Text(
                    ticket,
                    modifier = Modifier.padding(vertical = 5.dp)
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun SimplePage(title: String, description: String) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            title.uppercase(),
            fontSize = 26.sp,
            fontWeight = FontWeight.Bold,
            color = Purple
        )

        Spacer(Modifier.height(20.dp))

        Text(
            description,
            fontSize = 17.sp
        )
    }
}
