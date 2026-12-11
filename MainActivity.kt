package com.silvertrader.ai

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Bg = Color(0xFF0B1218)
private val Panel = Color(0xFF14212B)
private val Panel2 = Color(0xFF1B2C37)
private val Muted = Color(0xFF91A4B2)
private val Green = Color(0xFF35D39A)
private val Red = Color(0xFFFF6877)
private val White = Color(0xFFF3F7FA)
private val Gold = Color(0xFFD8B56D)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { SilverTraderApp() }
    }
}

@Composable
fun SilverTraderApp() {
    var tab by remember { mutableStateOf(0) }
    MaterialTheme(colorScheme = darkColorScheme(
        background = Bg, surface = Panel, primary = Green,
        onBackground = White, onSurface = White
    )) {
        Scaffold(
            containerColor = Bg,
            bottomBar = {
                NavigationBar(containerColor = Panel) {
                    val items = listOf("Panel", "Wykres", "Sygnały", "Statystyki", "Ustawienia")
                    val icons = listOf(Icons.Default.Dashboard, Icons.Default.ShowChart,
                        Icons.Default.Notifications, Icons.Default.Insights, Icons.Default.Settings)
                    items.forEachIndexed { index, label ->
                        NavigationBarItem(
                            selected = tab == index,
                            onClick = { tab = index },
                            icon = { Icon(icons[index], contentDescription = label) },
                            label = { Text(label, fontSize = 10.sp) },
                            colors = NavigationBarItemDefaults.colors(
                                selectedIconColor = Green,
                                selectedTextColor = Green,
                                unselectedIconColor = Muted,
                                unselectedTextColor = Muted,
                                indicatorColor = Panel2
                            )
                        )
                    }
                }
            }
        ) { padding ->
            when (tab) {
                0 -> Dashboard(Modifier.padding(padding))
                1 -> ChartScreen(Modifier.padding(padding))
                2 -> SignalsScreen(Modifier.padding(padding))
                3 -> StatsScreen(Modifier.padding(padding))
                else -> SettingsScreen(Modifier.padding(padding))
            }
        }
    }
}

@Composable
fun Page(modifier: Modifier = Modifier, content: @Composable ColumnScope.() -> Unit) {
    LazyColumn(
        modifier = modifier.fillMaxSize().background(Bg),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) { item { Column(verticalArrangement = Arrangement.spacedBy(14.dp), content = content) } }
}

@Composable
fun Header(subtitle: String = "AI MARKET INTELLIGENCE") {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Column {
            Text("SILVER TRADER", color = White, fontSize = 21.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Muted, fontSize = 10.sp, letterSpacing = 1.4.sp)
        }
        Surface(color = Color(0xFF183A31), shape = RoundedCornerShape(50)) {
            Text("TRYB DEMO", color = Green, modifier = Modifier.padding(horizontal = 12.dp, vertical = 7.dp), fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun PanelCard(content: @Composable ColumnScope.() -> Unit) {
    Surface(color = Panel, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp), content = content)
    }
}

@Composable
fun Label(text: String) = Text(text.uppercase(), color = Muted, fontSize = 10.sp, letterSpacing = 1.sp)

@Composable
fun Dashboard(modifier: Modifier = Modifier) {
    Page(modifier) {
        Header()
        PanelCard {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Label("Instrument")
                    Text("XAG / EUR", color = White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                    Text("IC Markets • MetaTrader 5", color = Muted, fontSize = 12.sp)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Label("Cena na żywo")
                    Text("--.-- €", color = White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                    Text("Oczekiwanie na MT5", color = Gold, fontSize = 10.sp)
                }
            }
        }
        PanelCard {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Analiza rynku", color = White, fontWeight = FontWeight.SemiBold)
                Text("DANE TESTOWE", color = Gold, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
            MiniChart()
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("M5", color = Muted, fontSize = 11.sp)
                Text("M15", color = Green, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                Text("H1", color = Muted, fontSize = 11.sp)
                Text("H4", color = Muted, fontSize = 11.sp)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            SignalTile("LONG", "--", "Sygnał kupna", Green, Modifier.weight(1f))
            SignalTile("SHORT", "--", "Sygnał sprzedaży", Red, Modifier.weight(1f))
        }
        PanelCard {
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Ocena sygnału", color = White, fontWeight = FontWeight.SemiBold)
                Text("-- / 100", color = White, fontWeight = FontWeight.Bold)
            }
            LinearProgressIndicator(progress = { 0f }, modifier = Modifier.fillMaxWidth(), color = Green, trackColor = Panel2)
            Text("Alert pojawi się po potwierdzeniu wyniku co najmniej 80/100.", color = Muted, fontSize = 12.sp)
        }
        PanelCard {
            Text("Status połączenia", color = White, fontWeight = FontWeight.SemiBold)
            StatusLine("MT5 / IC Markets", "Niepodłączono", Gold)
            StatusLine("Silnik analizy", "Projekt lokalny", Muted)
            StatusLine("Powiadomienia", "Do skonfigurowania", Muted)
        }
        Text("Wersja 1.0 • Sygnały informacyjne, bez wykonywania zleceń.", color = Muted, fontSize = 10.sp)
    }
}

@Composable
fun SignalTile(title: String, score: String, subtitle: String, color: Color, modifier: Modifier) {
    Surface(color = color.copy(alpha = 0.12f), shape = RoundedCornerShape(16.dp), modifier = modifier) {
        Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(title, color = color, fontWeight = FontWeight.Bold)
            Text(score, color = White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Muted, fontSize = 10.sp)
        }
    }
}

@Composable
fun StatusLine(name: String, value: String, color: Color) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(name, color = Muted, fontSize = 12.sp)
        Text(value, color = color, fontSize = 12.sp, fontWeight = FontWeight.Medium)
    }
}

@Composable
fun MiniChart() {
    Canvas(Modifier.fillMaxWidth().height(145.dp)) {
        val grid = Color(0xFF2B3C47)
        for (i in 1..3) {
            val y = size.height * i / 4
            drawLine(grid, Offset(0f, y), Offset(size.width, y), 1.dp.toPx())
        }
        val points = listOf(0.78f,0.68f,0.73f,0.50f,0.57f,0.42f,0.48f,0.30f,0.38f,0.23f,0.29f,0.13f,0.19f,0.10f)
        val path = Path()
        points.forEachIndexed { i, v ->
            val x = size.width * i / (points.size - 1)
            val y = size.height * v
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        drawPath(path, Green, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 3.dp.toPx()))
    }
}

@Composable
fun ChartScreen(modifier: Modifier = Modifier) {
    Page(modifier) {
        Header("WYKRES XAG / EUR")
        PanelCard {
            Text("XAG / EUR", color = White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text("Brak strumienia danych – podłącz MT5 na komputerze.", color = Gold, fontSize = 12.sp)
            MiniChart()
            Text("Wykres poglądowy. Po integracji zostanie zastąpiony rzeczywistymi świecami.", color = Muted, fontSize = 11.sp)
        }
        PanelCard {
            Text("Interwały", color = White, fontWeight = FontWeight.SemiBold)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf("M5", "M15", "H1", "H4").forEach { chip ->
                    Surface(color = Panel2, shape = RoundedCornerShape(8.dp)) {
                        Text(chip, color = if (chip == "M15") Green else White, modifier = Modifier.padding(horizontal = 14.dp, vertical = 9.dp))
                    }
                }
            }
        }
        PanelCard {
            Text("Wskaźniki", color = White, fontWeight = FontWeight.SemiBold)
            Text("EMA 20 / 50 / 200 • RSI 14 • MACD • ATR 14", color = Muted, fontSize = 12.sp)
        }
    }
}

@Composable
fun SignalsScreen(modifier: Modifier = Modifier) {
    Page(modifier) {
        Header("HISTORIA SYGNAŁÓW")
        PanelCard {
            Text("Brak zarejestrowanych sygnałów", color = White, fontWeight = FontWeight.SemiBold)
            Text("Gdy komputerowy Silver Trader AI wykryje układ z oceną co najmniej 80/100, sygnał pojawi się tutaj.", color = Muted, fontSize = 12.sp)
        }
        PanelCard {
            Text("Dane zapisywane dla każdego sygnału", color = White, fontWeight = FontWeight.SemiBold)
            listOf("Kierunek LONG / SHORT", "Czas i cena referencyjna", "Ocena oraz powody sygnału", "Poziomy SL i TP", "Wynik po zamknięciu scenariusza").forEach {
                Text("• $it", color = Muted, fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun StatsScreen(modifier: Modifier = Modifier) {
    Page(modifier) {
        Header("STATYSTYKI STRATEGII")
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MetricCard("Sygnały", "0", Modifier.weight(1f))
            MetricCard("Skuteczność", "--", Modifier.weight(1f))
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            MetricCard("Średnie R", "--", Modifier.weight(1f))
            MetricCard("LONG / SHORT", "--", Modifier.weight(1f))
        }
        PanelCard {
            Text("Wyniki będą liczone dopiero po zebraniu i ocenie rzeczywistych sygnałów.", color = Muted, fontSize = 12.sp)
            Text("Ocena 80/100 nie oznacza 80% prawdopodobieństwa zysku.", color = Gold, fontSize = 12.sp)
        }
    }
}

@Composable
fun MetricCard(label: String, value: String, modifier: Modifier) {
    Surface(color = Panel, shape = RoundedCornerShape(16.dp), modifier = modifier) {
        Column(Modifier.padding(14.dp)) {
            Label(label)
            Text(value, color = White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun SettingsScreen(modifier: Modifier = Modifier) {
    var threshold by remember { mutableFloatStateOf(80f) }
    var capital by remember { mutableStateOf("500 €") }
    var push by remember { mutableStateOf(true) }
    var quiet by remember { mutableStateOf(false) }
    Page(modifier) {
        Header("USTAWIENIA")
        PanelCard {
            Text("Strategia sygnałów", color = White, fontWeight = FontWeight.SemiBold)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Minimalna ocena", color = Muted, fontSize = 12.sp)
                Text("${threshold.toInt()} / 100", color = Green, fontWeight = FontWeight.Bold)
            }
            Slider(value = threshold, onValueChange = { threshold = it }, valueRange = 60f..95f, steps = 6)
            Text("Domyślna wartość: 80. Wynik jest oceną zgodności wskaźników, nie prognozą prawdopodobieństwa.", color = Muted, fontSize = 11.sp)
        }
        PanelCard {
            Text("Kalkulator ryzyka", color = White, fontWeight = FontWeight.SemiBold)
            Label("Kapitał testowy")
            OutlinedTextField(
                value = capital, onValueChange = { capital = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                label = { Text("Kwota kapitału") },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = White, unfocusedTextColor = White,
                    focusedBorderColor = Green, unfocusedBorderColor = Muted,
                    focusedLabelColor = Green, unfocusedLabelColor = Muted
                )
            )
            Text("Proponowane ryzyko na scenariusz: 0,5%–1% kapitału. Kalkulator nie składa zleceń.", color = Muted, fontSize = 11.sp)
        }
        PanelCard {
            Text("Powiadomienia", color = White, fontWeight = FontWeight.SemiBold)
            SettingSwitch("Powiadomienia push", push) { push = it }
            SettingSwitch("Nie przeszkadzać", quiet) { quiet = it }
        }
        PanelCard {
            Text("Połączenie", color = White, fontWeight = FontWeight.SemiBold)
            StatusLine("Broker", "IC Markets", Muted)
            StatusLine("Platforma", "MetaTrader 5", Muted)
            StatusLine("Instrument", "XAGEUR", Muted)
            StatusLine("Stan", "Niepodłączono", Gold)
        }
        Text("Ustawienia w tym prototypie są lokalne i demonstracyjne. Synchronizacja z serwerem zostanie dodana w kolejnej fazie.", color = Muted, fontSize = 10.sp)
    }
}

@Composable
fun SettingSwitch(title: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
        Text(title, color = White, fontSize = 12.sp)
        Switch(checked = checked, onCheckedChange = onChange)
    }
}
