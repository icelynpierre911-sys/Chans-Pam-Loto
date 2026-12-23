
package com.chanspamloto.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Purple = Color(0xFF6425A8)
private val LightBg = Color(0xFFF7F5FA)

data class Bet(
    val draw: String,
    val game: String,
    val number: String,
    val amount: Int
)

data class Sale(
    val code: String,
    val bets: List<Bet>
) {
    val total: Int get() = bets.sumOf { it.amount }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { ChansPamLotoApp() }
    }
}

@Composable
fun ChansPamLotoApp() {
    var page by remember { mutableStateOf("home") }
    var sales by remember { mutableStateOf(listOf<Sale>()) }
    var currentBets by remember { mutableStateOf(listOf<Bet>()) }
    var selectedSale by remember { mutableStateOf<Sale?>(null) }

    MaterialTheme {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(LightBg)
                .verticalScroll(rememberScrollState())
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                "CHANS PAM LOTO",
                fontSize = 27.sp,
                fontWeight = FontWeight.Bold,
                color = Purple
            )

            Spacer(Modifier.height(15.dp))

            if (page != "home") {
                Button(
                    onClick = { page = "home" },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple
                    )
                ) {
                    Text("← Retounen nan paj kouvèti")
                }
                Spacer(Modifier.height(18.dp))
            }

            when (page) {
                "home" -> {
                    Text("Byenveni nan sistèm jesyon bòlèt la")
                    Spacer(Modifier.height(25.dp))

                    MenuButton("🎟 Vann Tikè") { page = "ticket" }
                    MenuButton("💰 Peman") { page = "payment" }
                    MenuButton("↩ Ranbousman") { page = "refund" }
                    MenuButton("🎯 Tiraj") { page = "draw" }
                    MenuButton("📋 Istorik") { page = "history" }
                    MenuButton("📊 Rapò") { page = "report" }
                }

                "ticket" -> TicketPage(
                    bets = currentBets,
                    onAdd = { currentBets = currentBets + it },
                    onRemove = { currentBets = currentBets - it },
                    onFinish = {
                        if (currentBets.isNotEmpty()) {
                            val sale = Sale(
                                code = "CPL-${System.currentTimeMillis()}",
                                bets = currentBets
                            )
                            sales = sales + sale
                            currentBets = emptyList()
                            selectedSale = sale
                            page = "receipt"
                        }
                    }
                )

                "receipt" -> selectedSale?.let {
                    ReceiptPage(it)
                }

                "payment" -> TransactionPage(
                    title = "Peman",
                    sales = sales,
                    refund = false
                )

                "refund" -> TransactionPage(
                    title = "Ranbousman",
                    sales = sales,
                    refund = true
                )

                "draw" -> DrawPage()

                "history" -> HistoryPage(
                    sales = sales,
                    onSelect = {
                        selectedSale = it
                        page = "receipt"
                    }
                )

                "report" -> ReportPage(sales)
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
fun TicketPage(
    bets: List<Bet>,
    onAdd: (Bet) -> Unit,
    onRemove: (Bet) -> Unit,
    onFinish: () -> Unit
) {
    var draw by remember { mutableStateOf("NY Midi") }
    var game by remember { mutableStateOf("Loto 2 Chif") }
    var number by remember { mutableStateOf("") }
    var amount by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    val digits = when (game) {
        "Loto 2 Chif" -> 2
        "Loto 3 Chif" -> 3
        "Loto 4 Chif" -> 4
        else -> 5
    }

    Text("VANN TIKÈ", fontSize = 23.sp,
        fontWeight = FontWeight.Bold, color = Purple)

    Spacer(Modifier.height(15.dp))
    Text("Chwazi tiraj la")

    listOf("NY Midi", "NY Aswè", "Florida", "Georgia").forEach {
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(draw == it, { draw = it })
            Text(it)
        }
    }

    Spacer(Modifier.height(10.dp))
    Text("Chwazi kalite jwèt la")

    listOf(
        "Loto 2 Chif", "Loto 3 Chif",
        "Loto 4 Chif", "Loto 5 Chif"
    ).forEach {
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(game == it, { game = it; number = "" })
            Text(it)
        }
    }

    Spacer(Modifier.height(10.dp))

    OutlinedTextField(
        value = number,
        onValueChange = {
            if (it.all { c -> c.isDigit() } && it.length <= digits) {
                number = it
            }
        },
        label = { Text("Antre nimewo a ($digits chif)") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )

    OutlinedTextField(
        value = amount,
        onValueChange = {
            if (it.all { c -> c.isDigit() }) amount = it
        },
        label = { Text("Montan an HTG") },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )

    Spacer(Modifier.height(12.dp))

    Button(
        onClick = {
            val value = amount.toIntOrNull()
            message = when {
                number.length != digits ->
                    "Nimewo a dwe gen $digits chif."
                value == null || value <= 0 ->
                    "Antre yon montan ki valab."
                else -> {
                    onAdd(Bet(draw, game, number, value))
                    number = ""
                    amount = ""
                    "Nimewo ajoute avèk siksè."
                }
            }
        },
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(containerColor = Purple)
    ) {
        Text("Ajoute nimewo")
    }

    Text(message, color = Purple)

    Spacer(Modifier.height(18.dp))
    HorizontalDivider()
    Text("NIMEWO SOU TIKÈ A",
        fontWeight = FontWeight.Bold, color = Purple)

    bets.forEach {
        Card(
            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(10.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("${it.draw} • ${it.game}")
                    Text("${it.number} — ${it.amount} HTG")
                }
                TextButton(onClick = { onRemove(it) }) {
                    Text("Retire")
                }
            }
        }
    }

    val total = bets.sumOf { it.amount }
    Spacer(Modifier.height(12.dp))
    Text("TOTAL: $total HTG",
        fontSize = 20.sp, fontWeight = FontWeight.Bold,
        color = Purple)

    Button(
        onClick = onFinish,
        enabled = bets.isNotEmpty(),
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(containerColor = Purple)
    ) {
        Text("Fini vant lan")
    }
}

@Composable
fun ReceiptPage(sale: Sale) {
    Text("TIKÈ CHANS PAM LOTO",
        fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Purple)
    Spacer(Modifier.height(12.dp))
    Text("Kòd tikè: ${sale.code}")
    HorizontalDivider()
    sale.bets.forEach {
        Text("${it.draw} | ${it.game}")
        Text("Nimewo: ${it.number}")
        Text("Montan: ${it.amount} HTG")
        Spacer(Modifier.height(8.dp))
    }
    HorizontalDivider()
    Text("TOTAL: ${sale.total} HTG",
        fontWeight = FontWeight.Bold, fontSize = 20.sp)
    Text("Sa a se yon resi lokal pou demonstrasyon.")
}

@Composable
fun TransactionPage(
    title: String,
    sales: List<Sale>,
    refund: Boolean
) {
    var code by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Text(title, fontSize = 24.sp,
        fontWeight = FontWeight.Bold, color = Purple)
    Spacer(Modifier.height(15.dp))
    Text("Antre kòd tikè a")

    OutlinedTextField(
        value = code,
        onValueChange = { code = it },
        label = { Text("Kòd tikè") },
        modifier = Modifier.fillMaxWidth()
    )

    Button(
        onClick = {
            val sale = sales.find { it.code == code.trim() }
            message = when {
                code.isBlank() -> "Tanpri antre kòd tikè a."
                sale == null -> "Nou pa jwenn tikè sa a sou telefòn sa a."
                else -> "Tikè jwenn. Total: ${sale.total} HTG. Verifikasyon reyèl poko aktive."
            }
        },
        modifier = Modifier.fillMaxWidth(),
        colors = ButtonDefaults.buttonColors(containerColor = Purple)
    ) {
        Text(if (refund) "Verifye pou ranbousman" else "Verifye tikè a")
    }

    Spacer(Modifier.height(12.dp))
    Text(message, color = Purple)
}

@Composable
fun DrawPage() {
    var draw by remember { mutableStateOf("NY Midi") }
    var result by remember { mutableStateOf("") }

    Text("TIRAJ", fontSize = 24.sp,
        fontWeight = FontWeight.Bold, color = Purple)

    listOf("NY Midi", "NY Aswè", "Florida", "Georgia").forEach {
        Row(verticalAlignment = Alignment.CenterVertically) {
            RadioButton(draw == it, { draw = it })
            Text(it)
        }
    }

    OutlinedTextField(
        value = result,
        onValueChange = {
            if (it.all { c -> c.isDigit() } && it.length <= 5) result = it
        },
        label = { Text("Antre rezilta tiraj la") },
        modifier = Modifier.fillMaxWidth()
    )

    Text("Tiraj chwazi: $draw", color = Purple)
    Text("Rezilta antre: $result")
    Text("Rezilta sa a poko verifye sou yon sous ofisyèl.")
}

@Composable
fun HistoryPage(
    sales: List<Sale>,
    onSelect: (Sale) -> Unit
) {
    Text("ISTORIK VANT", fontSize = 23.sp,
        fontWeight = FontWeight.Bold, color = Purple)

    if (sales.isEmpty()) {
        Text("Pa gen tikè ki vann sou telefòn sa a ankò.")
    } else {
        sales.forEach { sale ->
            Card(
                modifier = Modifier.fillMaxWidth().padding(vertical = 5.dp),
                onClick = { onSelect(sale) }
            ) {
                Column(Modifier.padding(12.dp)) {
                    Text(sale.code, fontWeight = FontWeight.Bold)
                    Text("Kantite nimewo: ${sale.bets.size}")
                    Text("Total: ${sale.total} HTG")
                    Text("Peze pou wè tikè a.")
                }
            }
        }
    }
}

@Composable
fun ReportPage(sales: List<Sale>) {
    val total = sales.sumOf { it.total }
    val bets = sales.sumOf { it.bets.size }

    Text("RAPÒ VANT", fontSize = 23.sp,
        fontWeight = FontWeight.Bold, color = Purple)

    Spacer(Modifier.height(15.dp))
    Text("Kantite tikè: ${sales.size}")
    Text("Kantite nimewo vann: $bets")
    Text("Total lavant lokal: $total HTG")
    Text("Peman ak ranbousman poko antre nan rapò sa a.")
}
