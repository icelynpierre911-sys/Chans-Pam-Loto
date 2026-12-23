package com.chanspamloto.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Purple = Color(0xFF6425A8)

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
    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF7F5FA))
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "CHANS PAM LOTO",
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = Purple
            )

            Text(
                "Byenveni nan sistèm jesyon bòlèt la",
                color = Color.DarkGray
            )

            Spacer(Modifier.height(30.dp))

            MenuButton("🎟 Vann Tikè")
            MenuButton("💰 Peman")
            MenuButton("↩ Ranbousman")
            MenuButton("🎯 Tiraj")
            MenuButton("📋 Istorik")
            MenuButton("📊 Rapò")
        }
    }
}

@Composable
fun MenuButton(title: String) {
    Button(
        onClick = {},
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
