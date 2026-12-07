package com.example.chessacademy.data

data class TacticalLesson(
    val id: String,
    val title: String,
    val tag: String,
    val summary: String,
    val context: String,
    val objective: String,
    val setupMoves: List<String>,
    val whiteMoves: List<String>,
    val blackReplies: List<String?>,
    val stepFeedback: List<String>,
    val hint: String,
    val wrongMoveTip: String,
    val explanation: String,
    val takeaway: String,
    val completionText: String
) {
    companion object {
        val lessons = listOf(
            TacticalLesson(
                id = "fried-liver",
                title = "Fried Liver Attack",
                tag = "ITALIAN GAME • KING HUNT",
                summary = "Punish an inaccurate ...Nxd5 with a forcing knight sacrifice on f7.",
                context = "Position after 1.e4 e5 2.Nf3 Nc6 3.Bc4 Nf6 4.Ng5 d5 5.exd5 Nxd5. Black has just recaptured on d5.",
                objective = "Find the forcing move that attacks Black's queen and rook while dragging the king into the open.",
                setupMoves = listOf("e2e4","e7e5","g1f3","b8c6","f1c4","g8f6","f3g5","d7d5","e4d5","f6d5"),
                whiteMoves = listOf("g5f7","d1f3","b1c3"),
                blackReplies = listOf("e8f7","f7e6",null),
                stepFeedback = listOf(
                    "The knight sacrifice has pulled the king away from safety. Now bring the queen out with check.",
                    "The king has stepped into the centre. Develop with tempo: bring the queenside knight into the attack."
                ),
                hint = "Look at f7: the knight can capture there with check-like threats against the queen on d8 and rook on h8. Calculate forcing moves before grabbing material.",
                wrongMoveTip = "Look for a forcing move against f7. The target is not a pawn; it is the exposed king and the pieces behind it.",
                explanation = "6.Nxf7! Kxf7 7.Qf3+ Ke6 8.Nc3. White gives up a knight to pull Black's king into the centre, then develops with tempo. The point is the exposed king and White's lead in development, not a guaranteed forced win against accurate defence. Black can avoid this particular trap earlier with 5...Na5! instead of 5...Nxd5?.",
                takeaway = "When your opponent recaptures automatically, check every forcing move: checks, captures and threats against the queen. A material grab can allow a king hunt.",
                completionText = "You found the Fried Liver idea: Nxf7! followed by Qf3+ and rapid development. Remember that this line relies on Black's inaccurate 5...Nxd5?; it is not a forced win against best defence."
            ),
            TacticalLesson(
                id = "blackburne",
                title = "Blackburne Shilling Trap",
                tag = "ITALIAN GAME • DON'T GRAB THE BAIT",
                summary = "Black's ...Nd4 invites White to grab e5. Learn the safer way to meet the trap.",
                context = "Position after 1.e4 e5 2.Nf3 Nc6 3.Bc4 Nd4. Black's knight has jumped to d4 and the e5-pawn looks loose.",
                objective = "Do not take the e5-pawn with your knight. Capture the advanced knight on d4 instead.",
                setupMoves = listOf("e2e4","e7e5","g1f3","b8c6","f1c4","c6d4"),
                whiteMoves = listOf("f3d4"),
                blackReplies = listOf("e5d4"),
                stepFeedback = listOf("Correct: you removed the active knight. Black's e5-pawn recaptures on d4; White has avoided the queen raid and should continue developing."),
                hint = "The tempting 4.Nxe5? leaves your knight on e5 vulnerable to ...Qg5. Compare that with simply taking the knight on d4.",
                wrongMoveTip = "Don't take the e5-pawn. Black is setting a queen-and-knight trap with ...Qg5. Capture the knight that came to d4.",
                explanation = "The trap is 1.e4 e5 2.Nf3 Nc6 3.Bc4 Nd4?! 4.Nxe5? Qg5!, when Black attacks the knight on e5 and creates threats against g2. White should avoid the bait with 4.Nxd4!; after 4...exd4, continue developing rather than chasing pawns. The name is a historical nickname: this is a trap line, not a sound gambit that Black should expect to win by force.",
                takeaway = "When a pawn appears free, ask what your opponent's move is attacking and what forcing reply they have. Remove the active piece or consolidate before collecting material.",
                completionText = "Good defence. 4.Nxd4! avoids the Blackburne Shilling trap. The lesson is to recognise the ...Qg5 queen sortie before taking the e5-pawn."
            ),
            TacticalLesson(
                id = "legal",
                title = "Légal Trap",
                tag = "PHILIDOR DEFENCE • QUEEN TRAP",
                summary = "A pinned knight can sometimes move anyway when a mating attack is stronger than the queen.",
                context = "Position after 1.e4 e5 2.Nf3 d6 3.Bc4 Bg4 4.Nc3 g6. Black's bishop on g4 pins the knight on f3 to the queen.",
                objective = "Ignore the apparent pin and play Nxe5! If Black greedily takes your queen, finish with the mating sequence.",
                setupMoves = listOf("e2e4","e7e5","g1f3","d7d6","f1c4","c8g4","b1c3","g7g6"),
                whiteMoves = listOf("f3e5","c4f7","c3d5"),
                blackReplies = listOf("g4d1","e8e7",null),
                stepFeedback = listOf(
                    "The queen has been captured, but White has a forcing bishop check. The king cannot remain on e8.",
                    "The king has been driven to e7. Find the knight move that completes the mating net."
                ),
                hint = "The pinned knight can move because the bishop on c4 and knight on c3 can join a mating attack. Calculate the forcing checks after ...Bxd1.",
                wrongMoveTip = "Do not assume the pin makes Nxe5 impossible. Look at the king's escape squares and the bishop's diagonal toward f7.",
                explanation = "The classic trap runs 1.e4 e5 2.Nf3 d6 3.Bc4 Bg4 4.Nc3 g6? 5.Nxe5! Bxd1?? 6.Bxf7+ Ke7 7.Nd5#. This lesson starts from the position after 4...Bg4, before Black's ...g6 waiting move, to teach the central idea. The queen capture is a blunder: White's forcing checks and final knight move deliver mate. Black can decline the queen and defend instead.",
                takeaway = "A pin is not absolute. Before deciding a piece cannot move, calculate whether moving it creates a stronger threat, especially a forced checkmate.",
                completionText = "You completed the Légal mating pattern. The key idea is that a mating attack can outweigh the queen; Black must not greedily take the queen."
            )
        )
    }
}
