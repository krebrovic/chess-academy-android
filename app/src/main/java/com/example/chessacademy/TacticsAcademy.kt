package com.example.chessacademy

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.chessacademy.data.TacticalLesson

private val TacticsPanel = Color(0xFF1A251F)
private val TacticsGreen = Color(0xFF9BCB83)
private val TacticsMuted = Color(0xFF9BA99F)

@Composable
fun TacticsAcademy(onComplete: () -> Unit) {
    var selectedId by remember { mutableStateOf<String?>(null) }
    val lessons = TacticalLesson.lessons
    val lesson = lessons.firstOrNull { it.id == selectedId }
    if (lesson == null) {
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(start = 18.dp, end = 18.dp, top = 8.dp, bottom = 20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("TACTICAL TRAINING", color = TacticsGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Text("Learn to spot the trap", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Three famous Italian-opening tactics. Study the position, find the move on the board, then see why it works.", color = TacticsMuted, fontSize = 14.sp)
            }
            items(lessons) { item ->
                Surface(color = TacticsPanel, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth().clickable { selectedId = item.id }) {
                    Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Text(item.title, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Text(item.tag, color = TacticsGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                        Text(item.summary, color = TacticsMuted, fontSize = 13.sp)
                        Text("OPEN LESSON  →", color = TacticsGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            item { Text("Tip: before moving, ask what the opponent's last move changed and which pieces are now vulnerable.", color = TacticsMuted, fontSize = 12.sp) }
        }
    } else {
        TacticalLessonScreen(lesson, onBack = { selectedId = null }, onComplete = onComplete, onNext = {
            selectedId = lessons[(lessons.indexOf(lesson) + 1) % lessons.size].id
        })
    }
}

@Composable
private fun TacticalLessonScreen(
    lesson: TacticalLesson,
    onBack: () -> Unit,
    onComplete: () -> Unit,
    onNext: () -> Unit
) {
    var board by remember(lesson.id) { mutableStateOf(positionAfter(lesson.setupMoves)) }
    var stage by remember(lesson.id) { mutableIntStateOf(0) }
    var selected by remember(lesson.id) { mutableIntStateOf(-1) }
    var feedback by remember(lesson.id) { mutableStateOf("Find the move for White. Tap a white piece, then tap its destination square.") }
    var hintShown by remember(lesson.id) { mutableStateOf(false) }
    var completed by remember(lesson.id) { mutableStateOf(false) }
    val target = lesson.whiteMoves.getOrNull(stage)
    val targetSquare = target?.let { squareIndex(it.substring(2, 4)) } ?: -1

    fun attemptMove(from: Int, to: Int) {
        val move = squareName(from) + squareName(to)
        if (target != null && move == target) {
            var nextBoard = applyUci(board, move)
            val reply = lesson.blackReplies.getOrNull(stage)
            if (reply != null) nextBoard = applyUci(nextBoard, reply)
            board = nextBoard
            selected = -1
            hintShown = false
            if (stage + 1 >= lesson.whiteMoves.size) {
                completed = true
                feedback = lesson.completionText
                onComplete()
            } else {
                stage += 1
                feedback = lesson.stepFeedback[stage]
            }
        } else {
            selected = -1
            feedback = "Not quite. " + lesson.wrongMoveTip
        }
    }

    LazyColumn(
        modifier = Modifier.fillMaxWidth(),
        contentPadding = PaddingValues(start = 14.dp, end = 14.dp, top = 4.dp, bottom = 22.dp),
        verticalArrangement = Arrangement.spacedBy(11.dp)
    ) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onBack, contentPadding = PaddingValues(horizontal = 4.dp)) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null)
                    Text(" Lessons")
                }
                Spacer(Modifier.weight(1f))
                Text("STEP " + (if (completed) lesson.whiteMoves.size else stage + 1) + " / " + lesson.whiteMoves.size, color = TacticsGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Text(lesson.title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(lesson.context, color = TacticsMuted, fontSize = 13.sp)
        }
        item {
            Surface(color = TacticsPanel, shape = RoundedCornerShape(14.dp)) {
                Column(Modifier.fillMaxWidth().padding(13.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
                    Text(if (completed) "LESSON COMPLETE" else "YOUR OBJECTIVE", color = TacticsGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                    Text(if (completed) lesson.completionText else lesson.objective, color = Color.White, fontSize = 14.sp, fontWeight = FontWeight.Medium)
                }
            }
        }
        item {
            ChessPuzzleBoard(
                pieces = board,
                selected = selected,
                targetSquare = if (hintShown && !completed) targetSquare else -1,
                enabled = !completed,
                onSquareTap = { square ->
                    if (!completed) {
                        if (selected == -1) {
                            if (board[square].isUpperCase() && board[square] != '.') selected = square
                        } else if (square == selected) {
                            selected = -1
                        } else if (board[square].isUpperCase()) {
                            selected = square
                        } else {
                            attemptMove(selected, square)
                        }
                    }
                }
            )
            Text("White to move • Tap a piece, then its destination", color = TacticsMuted, fontSize = 11.sp, modifier = Modifier.fillMaxWidth(), textAlign = androidx.compose.ui.text.style.TextAlign.Center)
        }
        item {
            Surface(color = TacticsPanel, shape = RoundedCornerShape(14.dp)) {
                Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                    Text(if (completed) "WHY IT WORKS" else "COACH'S INSTRUCTION", color = TacticsGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    Text(feedback, color = Color.White, fontSize = 13.sp)
                    if (hintShown && !completed) Text(lesson.hint, color = TacticsGreen, fontSize = 13.sp)
                }
            }
        }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedButton(onClick = { hintShown = true; feedback = lesson.hint }, modifier = Modifier.weight(1f), enabled = !completed) { Text("Show hint") }
                OutlinedButton(
                    onClick = {
                        board = positionAfter(lesson.setupMoves)
                        stage = 0
                        selected = -1
                        completed = false
                        hintShown = false
                        feedback = "Find the move for White. Tap a white piece, then tap its destination square."
                    },
                    modifier = Modifier.weight(1f)
                ) { Text("Restart") }
            }
            if (completed) Button(onClick = onNext, modifier = Modifier.fillMaxWidth()) { Text("Next lesson") }
        }
        item {
            Text("THE IDEA", color = TacticsGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text(lesson.explanation, color = Color.White, fontSize = 13.sp)
            Text("WHAT TO REMEMBER", color = TacticsGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            Text(lesson.takeaway, color = Color.White, fontSize = 13.sp)
            Text("Guided curated line: the board checks the intended moves; it is not yet a general-purpose legal-move chessboard.", color = TacticsMuted, fontSize = 10.sp)
        }
    }
}

@Composable
private fun ChessPuzzleBoard(
    pieces: List<Char>,
    selected: Int,
    targetSquare: Int,
    enabled: Boolean,
    onSquareTap: (Int) -> Unit
) {
    Column(Modifier.fillMaxWidth().aspectRatio(1f).padding(horizontal = 2.dp)) {
        for (rank in 0..7) {
            Row(Modifier.weight(1f)) {
                for (file in 0..7) {
                    val index = rank * 8 + file
                    val light = (rank + file) % 2 == 0
                    val squareColor = when (index) {
                        selected -> Color(0xFFB7C96A)
                        targetSquare -> Color(0xFF83B96F)
                        else -> if (light) Color(0xFFE9D7B7) else Color(0xFF9B7654)
                    }
                    Box(
                        Modifier.weight(1f).fillMaxHeight().background(squareColor).clickable(enabled = enabled) { onSquareTap(index) },
                        contentAlignment = Alignment.Center
                    ) {
                        val piece = pieces[index]
                        Text(pieceGlyph(piece), fontSize = 28.sp, color = if (piece.isUpperCase()) Color(0xFFFFFEF5) else Color(0xFF171717))
                    }
                }
            }
        }
    }
}

private fun positionAfter(moves: List<String>): List<Char> {
    var board = "rnbqkbnrpppppppp................................PPPPPPPPRNBQKBNR".toList()
    moves.forEach { board = applyUci(board, it) }
    return board
}

private fun applyUci(position: List<Char>, uci: String): List<Char> {
    if (uci.length < 4) return position
    val board = position.toMutableList()
    val from = squareIndex(uci.substring(0, 2))
    val to = squareIndex(uci.substring(2, 4))
    if (from !in 0..63 || to !in 0..63) return position
    var piece = board[from]
    board[from] = '.'
    if (uci.length == 5) piece = if (piece.isUpperCase()) uci[4].uppercaseChar() else uci[4]
    board[to] = piece
    return board
}

private fun squareIndex(square: String): Int {
    if (square.length != 2) return -1
    val file = square[0] - 'a'
    val rank = square[1].digitToIntOrNull() ?: return -1
    return if (file in 0..7 && rank in 1..8) (8 - rank) * 8 + file else -1
}

private fun squareName(index: Int): String {
    if (index !in 0..63) return "??"
    return ('a' + index % 8).toString() + (8 - index / 8).toString()
}

private fun pieceGlyph(piece: Char): String = when (piece) {
    'K' -> "♔"; 'Q' -> "♕"; 'R' -> "♖"; 'B' -> "♗"; 'N' -> "♘"; 'P' -> "♙"
    'k' -> "♚"; 'q' -> "♛"; 'r' -> "♜"; 'b' -> "♝"; 'n' -> "♞"; 'p' -> "♟"
    else -> ""
}
