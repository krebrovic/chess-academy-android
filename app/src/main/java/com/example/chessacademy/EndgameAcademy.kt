package com.example.chessacademy

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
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
import com.github.bhlangonijr.chesslib.Board
import com.github.bhlangonijr.chesslib.Piece
import com.github.bhlangonijr.chesslib.Side
import com.github.bhlangonijr.chesslib.Square
import com.github.bhlangonijr.chesslib.move.Move
import kotlin.random.Random

private val EndPanel = Color(0xFF1A251F)
private val EndGreen = Color(0xFF9BCB83)
private val EndMuted = Color(0xFF9BA99F)
private val LightSquare = Color(0xFFE6E2D3)
private val DarkSquare = Color(0xFF78917C)

private data class EndgamePosition(
    val id: String,
    val title: String,
    val subtitle: String,
    val fen: String,
    val goal: String,
    val tip: String
)

private val playableEndgames = listOf(
    EndgamePosition(
        "rook", "Rook + king vs king", "Learn the box-and-shrink method",
        "8/8/8/8/8/2k5/8/4K2R w - - 0 1",
        "Checkmate the black king. Use your rook as a fence, then bring your king closer.",
        "The rook should cut off a rank or file. Your king does the close work; don't give endless checks."
    ),
    EndgamePosition(
        "queen", "Queen + king vs king", "Build a safe mating net",
        "8/8/8/8/8/2k5/8/4K2Q w - - 0 1",
        "Checkmate the black king without stalemating it.",
        "Use the queen to shrink the box, but keep it safe from the enemy king. Bring your king closer."
    ),
    EndgamePosition(
        "bishops", "Two bishops vs king", "Coordinate both diagonals",
        "8/8/8/8/8/2k5/8/2B1KB2 w - - 0 1",
        "Use both bishops and your king to drive the black king to the edge and mate.",
        "The bishops work best as a pair. Your king supports them and takes away escape squares."
    ),
    EndgamePosition(
        "bishop-knight", "Bishop + knight vs king", "The most technical basic mate",
        "8/8/8/8/8/2k5/8/2B1KN2 w - - 0 1",
        "Try to force checkmate with bishop, knight and king. This is a difficult technique.",
        "The mating corner must match your bishop's colour. Use the king to drive the defender toward that corner."
    )
)

@Composable
fun EndgameAcademy(onComplete: () -> Unit) {
    var selected by remember { mutableStateOf<EndgamePosition?>(null) }
    if (selected == null) {
        LazyColumn(
            Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("ENDGAME ACADEMY", color = EndGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Text("Play the ending", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                Text("Move the white pieces yourself. The black king is controlled by an offline opponent. Every move is checked against the chess rules.", color = EndMuted, fontSize = 14.sp)
            }
            items(playableEndgames.size) { index ->
                val drill = playableEndgames[index]
                Surface(color = EndPanel, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth().clickable { selected = drill }) {
                    Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Text(drill.title, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Text(drill.subtitle.uppercase(), color = EndGreen, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                        Text(drill.goal, color = EndMuted, fontSize = 13.sp)
                        Text("PLAY POSITION  →", color = EndGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            item { Text("Training note: these are real chess positions with legal moves, not multiple-choice questions.", color = EndMuted, fontSize = 12.sp) }
        }
    } else {
        PlayableEndgameScreen(
            position = selected!!,
            onBack = { selected = null },
            onComplete = onComplete
        )
    }
}

@Composable
private fun PlayableEndgameScreen(
    position: EndgamePosition,
    onBack: () -> Unit,
    onComplete: () -> Unit
) {
    var fen by remember(position.id) { mutableStateOf(position.fen) }
    var selectedSquare by remember(position.id) { mutableStateOf<Square?>(null) }
    var history by remember(position.id) { mutableStateOf(listOf(position.fen)) }
    var moveLabels by remember(position.id) { mutableStateOf(emptyList<String>()) }
    var message by remember(position.id) { mutableStateOf("Your move — White to play.") }
    var thinking by remember(position.id) { mutableStateOf(false) }
    var showTip by remember(position.id) { mutableStateOf(false) }

    val board = remember(fen) { Board().apply { loadFromFen(fen) } }
    val legalMoves = remember(fen) { board.legalMoves() }
    val isOver = board.isMated || board.isStaleMate || board.isDraw
    val isWhiteTurn = board.sideToMove == Side.WHITE
    val destinations = remember(fen, selectedSquare) {
        if (selectedSquare == null) emptySet()
        else legalMoves.filter { it.from == selectedSquare }.map { it.to }.toSet()
    }

    fun finishAfterMove(nextFen: String, label: String, userMove: Boolean) {
        fen = nextFen
        history = history + nextFen
        moveLabels = moveLabels + label
        selectedSquare = null
        val next = Board().apply { loadFromFen(nextFen) }
        when {
            next.isMated -> {
                message = if (userMove) "Checkmate! You finished the ending." else "Checkmate — the position is over."
                if (userMove) onComplete()
            }
            next.isStaleMate -> message = "Stalemate — draw. Try again and leave the king a legal move until the final check."
            next.isDraw -> message = "Draw. Restart and try a different plan."
            next.sideToMove == Side.BLACK -> message = "Black is thinking…"
            next.isKingAttacked -> message = "Check! Find a legal response."
            else -> message = "Your move — White to play."
        }
    }

    fun playBlackReply(currentFen: String) {
        val blackBoard = Board().apply { loadFromFen(currentFen) }
        val replies = blackBoard.legalMoves()
        if (replies.isEmpty()) return
        // A simple offline defensive king: prefer central squares and avoid moving toward the edge.
        val scored = replies.map { move ->
            val test = Board().apply { loadFromFen(currentFen); doMove(move, true) }
            val king = test.getPieceLocation(Piece.BLACK_KING).firstOrNull()
            val file = king?.file?.ordinal ?: 3
            val rank = king?.rank?.ordinal ?: 3
            val centreScore = 7 - (kotlin.math.abs(file * 2 - 7) + kotlin.math.abs(rank * 2 - 7))
            val checkPenalty = if (test.isKingAttacked) 20 else 0
            move to (centreScore - checkPenalty + Random.nextInt(0, 3))
        }
        val reply = scored.maxByOrNull { it.second }!!.first
        blackBoard.doMove(reply, true)
        finishAfterMove(blackBoard.fen, reply.toString(), false)
    }

    Column(
        Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 4.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            TextButton(onClick = onBack, contentPadding = PaddingValues(horizontal = 2.dp)) {
                Icon(Icons.Default.ArrowBack, null)
                Text(" Drills")
            }
            Spacer(Modifier.weight(1f))
            Text("WHITE TO MOVE", color = EndGreen, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        }
        Text(position.title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text(position.goal, color = EndMuted, fontSize = 13.sp)
        Surface(color = EndPanel, shape = RoundedCornerShape(12.dp)) {
            Text(message, color = Color.White, fontSize = 13.sp, modifier = Modifier.fillMaxWidth().padding(12.dp))
        }
        Column(Modifier.fillMaxWidth().aspectRatio(1f)) {
            for (rank in 7 downTo 0) {
                Row(Modifier.weight(1f)) {
                    for (file in 0..7) {
                        val square = Square.values()[rank * 8 + file]
                        val piece = board.getPiece(square)
                        val isSelected = selectedSquare == square
                        val isTarget = square in destinations
                        val base = if ((rank + file) % 2 == 0) LightSquare else DarkSquare
                        Box(
                            Modifier.weight(1f).fillMaxHeight()
                                .background(if (isSelected) Color(0xFFD8B65C) else base)
                                .then(if (isTarget) Modifier.border(3.dp, Color(0xFFB7D987)) else Modifier)
                                .clickable(enabled = !isOver && !thinking && isWhiteTurn) {
                                    if (selectedSquare != null && square in destinations) {
                                        val move = legalMoves.first { it.from == selectedSquare && it.to == square }
                                        val mover = Board().apply { loadFromFen(fen) }
                                        mover.doMove(move, true)
                                        val label = move.toString()
                                        finishAfterMove(mover.fen, label, true)
                                        if (!mover.isMated && !mover.isStaleMate && !mover.isDraw) {
                                            thinking = true
                                            playBlackReply(mover.fen)
                                            thinking = false
                                        }
                                    } else if (piece != Piece.NONE && piece.pieceSide == Side.WHITE) {
                                        selectedSquare = square
                                    } else {
                                        selectedSquare = null
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            if (piece != Piece.NONE) {
                                Text(piece.fanSymbol, fontSize = 29.sp, color = if (piece.pieceSide == Side.WHITE) Color(0xFFF9F7EE) else Color(0xFF202720))
                            }
                            if (isTarget && piece == Piece.NONE) {
                                Box(Modifier.size(9.dp).background(Color(0xFF42684A), RoundedCornerShape(50)))
                            }
                            if (file == 0) Text((rank + 1).toString(), Modifier.align(Alignment.TopStart).padding(2.dp), color = if ((rank + file) % 2 == 0) DarkSquare else LightSquare, fontSize = 8.sp)
                            if (rank == 0) Text(('a' + file).toString(), Modifier.align(Alignment.BottomEnd).padding(2.dp), color = if ((rank + file) % 2 == 0) DarkSquare else LightSquare, fontSize = 8.sp)
                        }
                    }
                }
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            OutlinedButton(
                onClick = {
                    if (history.size > 1) {
                        history = history.dropLast(2).ifEmpty { listOf(position.fen) }
                        moveLabels = moveLabels.dropLast(minOf(2, moveLabels.size))
                        fen = history.last()
                        selectedSquare = null
                        message = "Previous position restored."
                    }
                },
                enabled = history.size > 1,
                modifier = Modifier.weight(1f)
            ) { Text("Undo") }
            OutlinedButton(
                onClick = {
                    fen = position.fen
                    history = listOf(position.fen)
                    moveLabels = emptyList()
                    selectedSquare = null
                    message = "Position reset. Your move — White to play."
                },
                modifier = Modifier.weight(1f)
            ) { Text("Restart") }
            OutlinedButton(onClick = { showTip = !showTip }, modifier = Modifier.weight(1f)) { Text("Hint") }
        }
        if (showTip) {
            Surface(color = EndPanel, shape = RoundedCornerShape(12.dp)) {
                Text(position.tip, color = Color.White, fontSize = 13.sp, modifier = Modifier.padding(12.dp))
            }
        }
        if (isOver) {
            Text(
                when {
                    board.isMated -> "CHECKMATE"
                    board.isStaleMate -> "STALEMATE"
                    else -> "DRAW"
                },
                color = EndGreen, fontWeight = FontWeight.Bold, fontSize = 15.sp
            )
            Button(onClick = {
                fen = position.fen
                history = listOf(position.fen)
                moveLabels = emptyList()
                selectedSquare = null
                message = "Position reset. Your move — White to play."
            }, modifier = Modifier.fillMaxWidth()) { Text("Play again") }
        }
        Text("Moves: " + (moveLabels.takeLast(8).joinToString("  ").ifBlank { "—" }), color = EndMuted, fontSize = 11.sp)
        Text("Offline opponent: legal king moves with a basic edge-avoidance strategy. It is a training defender, not a full-strength chess engine.", color = EndMuted, fontSize = 10.sp)
    }
}
