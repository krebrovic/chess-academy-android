package com.example.chessacademy

import androidx.compose.foundation.background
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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val EndPanel = Color(0xFF1A251F)
private val EndGreen = Color(0xFF9BCB83)
private val EndMuted = Color(0xFF9BA99F)

private data class EndgameQuestion(
    val prompt: String,
    val options: List<String>,
    val correct: Int,
    val explanation: String,
    val boardHint: String
)

private data class EndgameDrill(
    val id: String,
    val title: String,
    val subtitle: String,
    val intro: String,
    val questions: List<EndgameQuestion>,
    val takeaway: String
)

private val endgameDrills = listOf(
    EndgameDrill(
        id = "rook-mate",
        title = "Rook + king vs lone king",
        subtitle = "Basic checkmate technique",
        intro = "Your extra material is overwhelming. The goal is not to chase the king with checks; use the rook to take away space, bring your king closer, then shrink the box.",
        questions = listOf(
            EndgameQuestion("What should your rook do first when the enemy king is in the centre?", listOf("Give random checks from behind", "Cut the king off along a rank or file", "Sacrifice itself to force the king forward"), 1, "Correct. The rook acts like a fence. It restricts the enemy king to one side of the board while your king walks closer.", "ROOK = FENCE"),
            EndgameQuestion("Your rook has restricted the king. What should your own king do?", listOf("Approach safely to support the rook and take away escape squares", "Stay on the opposite side of the board", "Chase the king alone"), 0, "Exactly. The king is an attacking piece in the endgame. Bring it close enough to control key squares, while keeping the rook safe.", "KING = SUPPORT"),
            EndgameQuestion("The enemy king is near the edge and your king is close. What is the general finishing method?", listOf("Keep shrinking the box with rook moves, using checks when useful", "Keep checking from the same distance", "Move the rook next to the enemy king unprotected"), 0, "Yes. Restrict, approach, restrict again. The rook delivers mate when the king has no legal escape squares and the checking rook is protected or cannot be captured.", "SHRINK THE BOX")
        ),
        takeaway = "Remember the sequence: cut off the king → bring your king closer → take away another rank/file → deliver a safe checkmate. Never leave the rook hanging next to the king."
    ),
    EndgameDrill(
        id = "queen-mate",
        title = "Queen + king vs lone king",
        subtitle = "Boxing the king in safely",
        intro = "The queen is powerful enough to force the king to the edge, but careless checks can cause stalemate or let the queen get captured. Your king helps control escape squares.",
        questions = listOf(
            EndgameQuestion("How should you use the queen to restrict the enemy king?", listOf("Keep the queen a safe distance away, controlling a rank/file", "Put the queen directly beside the king every move", "Give checks even if they let the king escape"), 0, "Correct. Use the queen to make a smaller box. Avoid unnecessary proximity: the opposing king can attack a queen that gets too close.", "QUEEN = MOVING WALL"),
            EndgameQuestion("Why bring your own king closer?", listOf("It controls escape squares and helps make the mating net safe", "It is not useful once you have a queen", "To block your queen's checks"), 0, "Exactly. Your king is part of the mating net. The queen restricts; your king takes away the remaining squares.", "KING = NET"),
            EndgameQuestion("The enemy king is trapped in the corner. What must you avoid?", listOf("Stalemating it by taking away every legal move without giving check", "Checking with the queen when it is protected", "Keeping your king nearby"), 0, "Right. Stalemate is a draw. Before the final move, make sure the enemy king is actually in check and has no legal move.", "CHECKMATE, NOT STALEMATE")
        ),
        takeaway = "Build a box with the queen, bring your king closer, and keep shrinking the box. Before the final move, distinguish checkmate from stalemate."
    ),
    EndgameDrill(
        id = "passed-pawn",
        title = "Stop the passed pawn",
        subtitle = "Don't let the opponent promote",
        intro = "A passed pawn can be more dangerous than several pieces if it is close to promotion. When the opponent has a runner, stopping it becomes your first priority.",
        questions = listOf(
            EndgameQuestion("Your opponent has a passed pawn one square from promotion. You have a rook and two bishops. What comes first?", listOf("Hunt the enemy king", "Stop or eliminate the passed pawn immediately", "Push your own pawn on the other side"), 1, "Correct. A pawn one step from promotion is an emergency. Use the rook to blockade or capture it, or calculate a forcing check that stops promotion.", "PROMOTION THREAT = URGENT"),
            EndgameQuestion("Where is a rook often strongest against a passed pawn?", listOf("Behind the passed pawn, where it can support or stop its advance", "On the opposite edge, away from the pawn", "Beside your own king doing nothing"), 0, "Yes. A rook behind a passed pawn is active: it can support your own passer or attack the enemy pawn from behind. Sometimes blockading in front is necessary if promotion is immediate.", "ROOK ACTIVE"),
            EndgameQuestion("You are materially winning but the opponent has a dangerous passer. What is the right mindset?", listOf("Material advantage means the pawn can be ignored", "Pause the attack, calculate the pawn race, and neutralise the passer", "Trade your rook for any random pawn"), 1, "Exactly. Count promotion moves and calculate forcing lines. Only resume the king hunt once the promotion threat is under control.", "CALCULATE THE RACE")
        ),
        takeaway = "Before every attack, scan for passed pawns. Count how many moves they need to promote, and compare that with your time to stop them. A passed pawn can change the evaluation completely."
    ),
    EndgameDrill(
        id = "conversion",
        title = "Convert the material advantage",
        subtitle = "Turn a winning position into a win",
        intro = "When you are up several pieces, your job changes. You do not need a spectacular attack. You need to remove counterplay, keep pieces protected, and simplify when it is safe.",
        questions = listOf(
            EndgameQuestion("You are up a rook and two minor pieces. Your opponent has a passed pawn. What is your first scan?", listOf("Can I give check?", "Can the pawn promote, and can it be stopped?", "Can I win another pawn?"), 1, "Correct. Neutralise the opponent's only practical counterplay before starting a slow mating attack.", "REMOVE COUNTERPLAY"),
            EndgameQuestion("Your pieces are scattered and the enemy king is running. What should you do?", listOf("Coordinate your pieces and restrict escape squares", "Send one piece after the king at a time", "Offer pieces one by one to force checks"), 0, "Exactly. A mating net is built by coordinated pieces. Each piece should cover squares or protect another attacker.", "COORDINATE"),
            EndgameQuestion("You can safely trade your rook for the opponent's last active piece and remain with a winning king-and-pawn ending. Should you consider it?", listOf("Yes, if you have calculated the resulting pawn ending is won", "Never exchange pieces when ahead", "Only if the trade looks exciting"), 0, "Yes. Simplification is often the easiest conversion, but calculate the resulting ending first. A careless exchange can turn a win into a draw.", "SIMPLIFY WITH CALCULATION")
        ),
        takeaway = "Winning technique: stop counterplay, protect your pieces, coordinate, and simplify only when the resulting ending is still won. Don't rush to checkmate."
    )
)

@Composable
fun EndgameAcademy(onComplete: () -> Unit) {
    var selected by remember { mutableStateOf<String?>(null) }
    val drill = endgameDrills.firstOrNull { it.id == selected }
    if (drill == null) {
        LazyColumn(Modifier.fillMaxWidth(), contentPadding = PaddingValues(horizontal = 18.dp, vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item {
                Text("ENDGAME ACADEMY", color = EndGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.5.sp)
                Text("Learn to finish the game", color = Color.White, fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Practice converting material advantages, delivering basic mates and stopping dangerous pawns. Each drill has questions, feedback and a takeaway.", color = EndMuted, fontSize = 14.sp)
            }
            items(endgameDrills.size) { index ->
                val item = endgameDrills[index]
                Surface(color = EndPanel, shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth().clickable { selected = item.id }) {
                    Column(Modifier.padding(17.dp), verticalArrangement = Arrangement.spacedBy(7.dp)) {
                        Text(item.title, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.Bold)
                        Text(item.subtitle.uppercase(), color = EndGreen, fontSize = 10.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                        Text(item.intro, color = EndMuted, fontSize = 13.sp, maxLines = 3)
                        Text("START DRILL  →", color = EndGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
                    }
                }
            }
            item { Text("Training principle: when ahead, don't rush. Remove counterplay first.", color = EndMuted, fontSize = 12.sp) }
        }
    } else {
        EndgameDrillScreen(drill, onBack = { selected = null }, onComplete = onComplete)
    }
}

@Composable
private fun EndgameDrillScreen(drill: EndgameDrill, onBack: () -> Unit, onComplete: () -> Unit) {
    var questionIndex by remember(drill.id) { mutableIntStateOf(0) }
    var selectedAnswer by remember(drill.id) { mutableIntStateOf(-1) }
    var answered by remember(drill.id) { mutableStateOf(false) }
    var correctCount by remember(drill.id) { mutableIntStateOf(0) }
    val finished = questionIndex >= drill.questions.size
    val question = drill.questions.getOrNull(questionIndex)

    LazyColumn(Modifier.fillMaxWidth(), contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        item {
            Row(verticalAlignment = Alignment.CenterVertically) {
                TextButton(onClick = onBack, contentPadding = PaddingValues(horizontal = 4.dp)) { Icon(Icons.Default.ArrowBack, null); Text(" Drills") }
                Spacer(Modifier.weight(1f))
                Text(if (finished) "COMPLETE" else "QUESTION ${questionIndex + 1} / ${drill.questions.size}", color = EndGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold)
            }
            Text(drill.title, color = Color.White, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            Text(drill.intro, color = EndMuted, fontSize = 13.sp)
        }
        if (!finished && question != null) {
            item {
                Surface(color = EndPanel, shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(question.boardHint, color = EndGreen, fontSize = 11.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
                        Text(question.prompt, color = Color.White, fontSize = 17.sp, fontWeight = FontWeight.SemiBold)
                    }
                }
            }
            items(question.options.size) { index ->
                val isCorrect = index == question.correct
                val bg = if (answered && isCorrect) Color(0xFF294A35) else if (answered && index == selectedAnswer) Color(0xFF57332D) else EndPanel
                Surface(color = bg, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth().clickable(enabled = !answered) { selectedAnswer = index; answered = true; if (isCorrect) correctCount++ }) {
                    Row(Modifier.padding(15.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(listOf("A","B","C")[index], color = EndGreen, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.width(12.dp))
                        Text(question.options[index], color = Color.White, fontSize = 13.sp, modifier = Modifier.weight(1f))
                        if (answered && isCorrect) Text("✓", color = EndGreen, fontSize = 20.sp)
                    }
                }
            }
            if (answered) {
                item {
                    Surface(color = EndPanel, shape = RoundedCornerShape(12.dp)) {
                        Column(Modifier.fillMaxWidth().padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(if (selectedAnswer == question.correct) "CORRECT" else "NOT QUITE", color = if (selectedAnswer == question.correct) EndGreen else Color(0xFFE5B078), fontWeight = FontWeight.Bold, fontSize = 11.sp)
                            Text(question.explanation, color = Color.White, fontSize = 13.sp)
                        }
                    }
                    Button(onClick = {
                        if (questionIndex + 1 >= drill.questions.size) { questionIndex++; onComplete() }
                        else { questionIndex++; selectedAnswer = -1; answered = false }
                    }, modifier = Modifier.fillMaxWidth()) { Text(if (questionIndex + 1 == drill.questions.size) "Finish drill" else "Next question") }
                }
            }
        } else {
            item {
                Surface(color = EndPanel, shape = RoundedCornerShape(16.dp)) {
                    Column(Modifier.fillMaxWidth().padding(18.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("DRILL COMPLETE", color = EndGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
                        Text("$correctCount / ${drill.questions.size} correct", color = Color.White, fontSize = 25.sp, fontWeight = FontWeight.Bold)
                        Text(drill.takeaway, color = Color.White, fontSize = 14.sp)
                        Button(onClick = { questionIndex = 0; selectedAnswer = -1; answered = false; correctCount = 0 }, modifier = Modifier.fillMaxWidth()) { Text("Try again") }
                    }
                }
            }
        }
    }
}
