package com.example.chessacademy

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chessacademy.data.ChessContent
import com.example.chessacademy.data.Opening

private val Ink = Color(0xFF101713)
private val Panel = Color(0xFF1A251F)
private val Green = Color(0xFF9BCB83)
private val Muted = Color(0xFF9BA99F)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("academy", MODE_PRIVATE)
        setContent {
            var completed by remember { mutableIntStateOf(prefs.getInt("completed", 0)) }
            MaterialTheme(colorScheme = darkColorScheme(primary = Green, background = Ink, surface = Panel)) {
                AcademyApp(completed = completed, onComplete = {
                    completed += 1
                    prefs.edit().putInt("completed", completed).apply()
                })
            }
        }
    }
}

@Composable
private fun AcademyApp(completed: Int, onComplete: () -> Unit) {
    var tab by remember { mutableStateOf("Home") }
    var selected by remember { mutableStateOf<Opening?>(null) }
    Surface(Modifier.fillMaxSize(), color = Ink) {
        Column(Modifier.fillMaxSize()) {
            Row(Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 18.dp), verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text("CHESS ACADEMY", color = Green, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                    Text(selected?.name ?: tab, color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                }
                Surface(color = Panel, shape = CircleShape) { Text("♞", Modifier.padding(horizontal = 14.dp, vertical = 8.dp), color = Green, fontSize = 24.sp) }
            }
            Box(Modifier.weight(1f).fillMaxWidth()) {
                if (selected != null) {
                    LessonScreen(selected!!, onBack = { selected = null }, onComplete = onComplete)
                } else {
                    when (tab) {
                        "Home" -> HomeScreen(completed, onOpen = { selected = it }, onNavigate = { tab = it })
                        "Openings" -> OpeningsScreen(onOpen = { selected = it })
                        "Tactics" -> TacticsAcademy(onComplete = onComplete)
                        "Endgames" -> EndgameAcademy(onComplete = onComplete)
                        "Progress" -> ProgressScreen(completed)
                    }
                }
            }
            // Persistent navigation: remains visible inside lessons as well as academy screens.
            NavigationBar(containerColor = Panel, contentColor = Green) {
                listOf("Home" to Icons.Default.Home, "Openings" to Icons.Default.MenuBook, "Tactics" to Icons.Default.Bolt, "Endgames" to Icons.Default.SportsKabaddi, "Progress" to Icons.Default.Insights).forEach { (name, icon) ->
                    NavigationBarItem(
                        selected = tab == name && selected == null,
                        onClick = { tab = name; selected = null },
                        icon = { Icon(icon, null) },
                        label = { Text(name, maxLines = 1) },
                        colors = NavigationBarItemDefaults.colors(selectedTextColor = Green, indicatorColor = Color(0xFF2B3B30), unselectedTextColor = Muted)
                    )
                }
            }
        }
    }
}
@Composable
private fun HomeScreen(completed: Int, onOpen: (Opening) -> Unit, onNavigate: (String) -> Unit) {
    LazyColumn(contentPadding = PaddingValues(start = 18.dp, end = 18.dp, bottom = 20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        item {
            Surface(color = Panel, shape = RoundedCornerShape(22.dp)) {
                Column(Modifier.fillMaxWidth().padding(20.dp)) {
                    Text("YOUR TRAINING JOURNEY", color = Green, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                    Spacer(Modifier.height(8.dp))
                    Text("800 → 1,200", color = Color.White, fontSize = 30.sp, fontWeight = FontWeight.Bold)
                    Text("Build stronger decisions, one position at a time.", color = Muted, fontSize = 14.sp)
                    Spacer(Modifier.height(16.dp))
                    LinearProgressIndicator(progress = { (completed / 30f).coerceIn(0f, 1f) }, modifier = Modifier.fillMaxWidth().height(7.dp), color = Green, trackColor = Color(0xFF34443A))
                    Spacer(Modifier.height(7.dp))
                    Text("$completed lessons completed", color = Muted, fontSize = 12.sp)
                }
            }
        }
        item { SectionTitle("Continue learning", "Pick up where you left off") }
        item { FeatureCard("Opening Academy", "Classical openings, plans and traps", "♜", Green) { onNavigate("Openings") } }
        item { FeatureCard("Tactics Academy", "Forks, pins, combinations and defence", "⚔", Color(0xFFE3B66E)) { onNavigate("Tactics") } }
        item { FeatureCard("Endgame Academy", "Convert advantages, stop pawns and deliver mate", "♚", Green) { onNavigate("Endgames") } }
        item { SectionTitle("Start with the classics", "A small, curated starter library") }
        items(ChessContent.openings.take(3)) { opening -> OpeningRow(opening) { onOpen(opening) } }
        item { Text("Works offline • Your progress stays on this device", color = Muted, fontSize = 12.sp, modifier = Modifier.padding(vertical = 8.dp)) }
    }
}

@Composable
private fun OpeningsScreen(onOpen: (Opening) -> Unit) {
    LazyColumn(contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        item { Text("Learn the ideas, not just the moves. Choose an opening to explore its first moves and strategic plan.", color = Muted, fontSize = 14.sp) }
        items(ChessContent.openings) { OpeningRow(it) { onOpen(it) } }
    }
}

@Composable
private fun OpeningRow(opening: Opening, onClick: () -> Unit) {
    Surface(color = Panel, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth().clickable { onClick() }) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Surface(color = Color(0xFF2B3B30), shape = RoundedCornerShape(12.dp)) { Text("♟", Modifier.padding(12.dp), color = Green, fontSize = 24.sp) }
            Spacer(Modifier.width(13.dp))
            Column(Modifier.weight(1f)) {
                Text(opening.name, color = Color.White, fontWeight = FontWeight.SemiBold, fontSize = 16.sp)
                Text("${opening.family} • ${opening.difficulty}", color = Muted, fontSize = 12.sp)
                Text(opening.description, color = Color(0xFFD0D8D1), fontSize = 12.sp, maxLines = 2)
            }
            Icon(Icons.Default.ChevronRight, null, tint = Muted)
        }
    }
}

@Composable
private fun LessonScreen(opening: Opening, onBack: () -> Unit, onComplete: () -> Unit) {
    var ply by remember(opening.id) { mutableIntStateOf(0) }
    val allMoves = opening.moves
    val fen = remember(ply) { boardAfter(allMoves.take(ply).map { it.first }) }
    Column(Modifier.fillMaxSize().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack) { Icon(Icons.Default.ArrowBack, null); Text(" Library") }
            Spacer(Modifier.weight(1f))
            Text("MOVE $ply / ${allMoves.size}", color = Green, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        }
        Text(opening.description, color = Muted, fontSize = 14.sp)
        ChessBoard(fen)
        Surface(color = Panel, shape = RoundedCornerShape(14.dp)) {
            Column(Modifier.fillMaxWidth().padding(15.dp)) {
                Text(if (ply == 0) "Starting position" else "${allMoves[ply - 1].first.take(2)} → ${allMoves[ply - 1].first.takeLast(2)}", color = Green, fontWeight = FontWeight.Bold)
                Text(if (ply == 0) "Press Next to begin. Think about what the move is trying to achieve." else allMoves[ply - 1].second, color = Color.White, fontSize = 14.sp)
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(onClick = { ply = (ply - 1).coerceAtLeast(0) }, modifier = Modifier.weight(1f), enabled = ply > 0) { Text("Back") }
            Button(onClick = { if (ply < allMoves.size) ply++ else { onComplete(); ply = 0 } }, modifier = Modifier.weight(1f)) { Text(if (ply < allMoves.size) "Next move" else "Complete lesson") }
        }
        Text("Strategic plan", color = Green, fontWeight = FontWeight.Bold)
        Text(opening.plan, color = Color.White, fontSize = 14.sp)
        Text("Trap awareness", color = Green, fontWeight = FontWeight.Bold)
        Text(opening.trap, color = Color.White, fontSize = 14.sp)
        Text("Lesson moves are curated examples. Full legal move validation and free-play analysis are part of the next chess-engine milestone.", color = Muted, fontSize = 11.sp)
    }
}

private fun boardAfter(ucis: List<String>): List<Char> {
    val b = "rnbqkbnrpppppppp................................PPPPPPPPRNBQKBNR".toMutableList()
    for (uci in ucis) {
        if (uci.length < 4) continue
        val from = (8 - uci[1].digitToInt()) * 8 + (uci[0] - 'a')
        val to = (8 - uci[3].digitToInt()) * 8 + (uci[2] - 'a')
        if (from in 0..63 && to in 0..63) { b[to] = b[from]; b[from] = '.' }
    }
    return b
}

@Composable
private fun ChessBoard(pieces: List<Char>) {
    Column(Modifier.fillMaxWidth().aspectRatio(1f)) {
        for (rank in 0..7) Row(Modifier.weight(1f)) {
            for (file in 0..7) {
                val p = pieces[rank * 8 + file]
                val light = (rank + file) % 2 == 0
                Box(Modifier.weight(1f).fillMaxHeight().background(if (light) Color(0xFFE9D7B7) else Color(0xFF9B7654)), contentAlignment = Alignment.Center) {
                    Text(pieceGlyph(p), fontSize = 29.sp, color = if (p.isUpperCase()) Color(0xFFFFFEF5) else Color(0xFF171717))
                }
            }
        }
    }
}

private fun pieceGlyph(p: Char) = when (p) { 'K' -> "♔"; 'Q' -> "♕"; 'R' -> "♖"; 'B' -> "♗"; 'N' -> "♘"; 'P' -> "♙"; 'k' -> "♚"; 'q' -> "♛"; 'r' -> "♜"; 'b' -> "♝"; 'n' -> "♞"; 'p' -> "♟"; else -> "" }

@Composable
private fun FeatureCard(title: String, subtitle: String, symbol: String, accent: Color, onClick: () -> Unit) {
    Surface(color = Panel, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth().clickable { onClick() }) {
        Row(Modifier.padding(17.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(symbol, color = accent, fontSize = 30.sp)
            Spacer(Modifier.width(14.dp))
            Column(Modifier.weight(1f)) { Text(title, color = Color.White, fontWeight = FontWeight.Bold); Text(subtitle, color = Muted, fontSize = 12.sp) }
            Icon(Icons.Default.ChevronRight, null, tint = Muted)
        }
    }
}

@Composable
private fun SectionTitle(title: String, subtitle: String) { Column { Text(title, color = Color.White, fontWeight = FontWeight.Bold, fontSize = 18.sp); Text(subtitle, color = Muted, fontSize = 12.sp) } }

@Composable
private fun ProgressScreen(completed: Int) {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
        Text("Your learning progress", color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Surface(color = Panel, shape = RoundedCornerShape(18.dp)) { Column(Modifier.fillMaxWidth().padding(18.dp)) { Text("Lessons completed", color = Muted); Text("$completed", color = Green, fontSize = 34.sp, fontWeight = FontWeight.Bold); Text("Your progress is stored locally on this phone.", color = Muted, fontSize = 12.sp) } }
        Text("Next: track accuracy by opening, tactical theme and recurring mistake.", color = Color.White)
    }
}

@Composable
private fun LearningPlaceholder(title: String, description: String, note: String) {
    Column(Modifier.fillMaxSize().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(title, color = Color.White, fontSize = 23.sp, fontWeight = FontWeight.Bold)
        Text(description, color = Muted)
        Surface(color = Panel, shape = RoundedCornerShape(16.dp)) { Text(note, Modifier.padding(18.dp), color = Color.White) }
        Text("This module is intentionally a placeholder in the first foundation build. Next we will add verified exercises and legal move handling.", color = Muted, fontSize = 12.sp)
    }
}
