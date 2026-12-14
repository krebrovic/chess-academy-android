package com.example.chessacademy

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chessacademy.data.TrapLesson

private val TrapPanel = Color(0xFF1A251F)
private val TrapGreen = Color(0xFF9BCB83)
private val TrapMuted = Color(0xFF9BA99F)

@Composable
fun TacticsAcademy(onComplete: () -> Unit) {
    var selectedId by remember { mutableStateOf<String?>(null) }
    val lessons = TrapLesson.lessons
    val lesson = lessons.firstOrNull { it.id == selectedId }
    if (lesson == null) {
        LazyColumn(Modifier.fillMaxWidth(), contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 8.dp, bottom = 22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Text("OPENING TRAP LIBRARY", color = TrapGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Text("Watch the whole trap unfold", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Step through every move, see the critical mistake, and learn whether the line ends in mate, a queen win, or an attack.", color = TrapMuted, fontSize = 14.sp)
            }
            itemsIndexed(lessons) { _, item ->
                Surface(color = TrapPanel, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth().clickable { selectedId = item.id }) {
                    Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Text(item.title, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Text(item.opening + "  •  " + item.difficulty, color = TrapGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text(item.summary, color = TrapMuted, fontSize = 13.sp)
                        Text(item.result, color = Color(0xFFE5C58C), fontSize = 12.sp)
                        Text("OPEN WALKTHROUGH  →", color = TrapGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            item { Text("Traps depend on an opponent's mistake. Each lesson also explains how to avoid falling for it.", color = TrapMuted, fontSize = 12.sp) }
        }
    } else {
        TrapWalkthrough(lesson, onBack = { selectedId = null }, onComplete = onComplete)
    }
}

@Composable
private fun TrapWalkthrough(lesson: TrapLesson, onBack: () -> Unit, onComplete: () -> Unit) {
    var ply by remember(lesson.id) { mutableIntStateOf(0) }
    val pieces = remember(lesson.id, ply) { trapBoardAfter(lesson.moves.take(ply).map { it.uci }) }
    val finished = ply >= lesson.moves.size
    val current = lesson.moves.getOrNull((ply - 1).coerceAtLeast(0))
    LazyColumn(Modifier.fillMaxWidth(), contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 2.dp, bottom = 22.dp), verticalArrangement = Arrangement.spacedBy(11.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onBack, contentPadding = PaddingValues(horizontal = 4.dp)) { Icon(Icons.Default.ArrowBack, contentDescription = null); Text(" Library") }
                Spacer(Modifier.weight(1f))
                Text("MOVE $ply / ${lesson.moves.size}", color = TrapGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Text(lesson.title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(lesson.opening, color = TrapGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            Text(lesson.summary, color = TrapMuted, fontSize = 13.sp)
        }
        item {
            Surface(color = TrapPanel, shape = RoundedCornerShape(14.dp)) {
                Column(Modifier.fillMaxWidth().padding(13.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text(if (finished) "TRAP COMPLETE" else if (ply == 0) "STARTING POSITION" else current?.san ?: "", color = TrapGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(if (finished) lesson.result else if (ply == 0) "Press Next move to begin. Watch how the position changes and look for the opponent's mistake." else current?.explanation ?: "", color = Color.White, fontSize = 14.sp)
                }
            }
        }
        item {
            TrapChessBoard(pieces)
            Text("White at the bottom • Full move-by-move replay", color = TrapMuted, fontSize = 10.sp, modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center)
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { ply = (ply - 1).coerceAtLeast(0) }, modifier = Modifier.weight(1f), enabled = ply > 0) { Text("Back") }
                Button(onClick = { if (ply < lesson.moves.size) { ply += 1; if (ply == lesson.moves.size) onComplete() } }, modifier = Modifier.weight(1f), enabled = !finished) { Text("Next move") }
                OutlinedButton(onClick = { ply = 0 }, modifier = Modifier.weight(1f), enabled = ply > 0) { Text("Restart") }
            }
        }
        item { Text("MOVE LIST", color = TrapGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp) }
        itemsIndexed(lesson.moves) { index, move ->
            Surface(color = if (index == ply - 1) Color(0xFF304536) else TrapPanel, shape = RoundedCornerShape(9.dp), modifier = Modifier.fillMaxWidth().clickable { ply = index + 1 }) {
                Row(Modifier.padding(horizontal = 12.dp, vertical = 9.dp), verticalAlignment = Alignment.CenterVertically) {
                    Text(move.san, color = if (index == ply - 1) TrapGreen else Color.White, fontWeight = if (index == ply - 1) FontWeight.Bold else FontWeight.Normal, fontSize = 13.sp, modifier = Modifier.width(72.dp))
                    Text(move.explanation, color = TrapMuted, fontSize = 11.sp, modifier = Modifier.weight(1f))
                }
            }
        }
        item {
            Surface(color = TrapPanel, shape = RoundedCornerShape(14.dp)) {
                Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text("THE CRITICAL MISTAKE", color = TrapGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(lesson.trigger, color = Color.White, fontSize = 13.sp)
                    Text("HOW TO AVOID IT", color = TrapGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(lesson.escape, color = Color.White, fontSize = 13.sp)
                    Text("WHAT TO REMEMBER", color = TrapGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(lesson.takeaway, color = Color.White, fontSize = 13.sp)
                    Text("Curated demonstration, not a forced result against best defence. ICBM wins the queen; the Fried Liver line creates an attack rather than a forced mate.", color = TrapMuted, fontSize = 10.sp)
                }
            }
        }
    }
}

@Composable
private fun TrapChessBoard(pieces: List<Char>) {
    Column(Modifier.fillMaxWidth().aspectRatio(1f).padding(horizontal = 2.dp)) {
        for (rank in 0..7) Row(Modifier.weight(1f)) {
            for (file in 0..7) {
                val index = rank * 8 + file
                val light = (rank + file) % 2 == 0
                Box(Modifier.weight(1f).fillMaxHeight().background(if (light) Color(0xFFE9D7B7) else Color(0xFF9B7654)), contentAlignment = Alignment.Center) {
                    val piece = pieces[index]
                    Text(trapPieceGlyph(piece), fontSize = 28.sp, color = if (piece.isUpperCase()) Color(0xFFFFFEF5) else Color(0xFF171717))
                }
            }
        }
    }
}

private fun trapBoardAfter(moves: List<String>): List<Char> {
    val board = "rnbqkbnrpppppppp................................PPPPPPPPRNBQKBNR".toMutableList()
    for (uci in moves) {
        if (uci.length < 4) continue
        val fromFile = uci[0] - 'a'
        val fromRank = uci[1].digitToIntOrNull() ?: continue
        val toFile = uci[2] - 'a'
        val toRank = uci[3].digitToIntOrNull() ?: continue
        val from = (8 - fromRank) * 8 + fromFile
        val to = (8 - toRank) * 8 + toFile
        if (from !in 0..63 || to !in 0..63) continue
        var piece = board[from]
        board[from] = '.'
        if (uci.length == 5) piece = if (piece.isUpperCase()) uci[4].uppercaseChar() else uci[4]
        board[to] = piece
    }
    return board
}

private fun trapPieceGlyph(piece: Char): String = when (piece) {
    'K' -> "♔"; 'Q' -> "♕"; 'R' -> "♖"; 'B' -> "♗"; 'N' -> "♘"; 'P' -> "♙"
    'k' -> "♚"; 'q' -> "♛"; 'r' -> "♜"; 'b' -> "♝"; 'n' -> "♞"; 'p' -> "♟"
    else -> ""
}
