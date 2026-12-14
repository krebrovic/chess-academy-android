package com.example.chessacademy.data

data class TrapMove(val uci: String, val san: String, val explanation: String)

data class TrapLesson(
    val id: String,
    val title: String,
    val opening: String,
    val difficulty: String,
    val summary: String,
    val trigger: String,
    val moves: List<TrapMove>,
    val result: String,
    val escape: String,
    val takeaway: String
) {
    companion object {
        val lessons = listOf(
            TrapLesson(
                id = "blackburne",
                title = "Blackburne Shilling Trap",
                opening = "Italian Game · C50",
                difficulty = "Club level",
                summary = "Black offers a pawn that looks free. If White grabs it and then chases more material, Black's queen and knight coordinate a smothered mate.",
                trigger = "3...Nd4!? is the bait. The critical mistake is 4.Nxe5?; White should prefer 4.O-O or 4.Nxd4.",
                moves = listOf(
                    TrapMove("e2e4","1. e4","White takes central space."),
                    TrapMove("e7e5","1... e5","Black contests the centre."),
                    TrapMove("g1f3","2. Nf3","Develops and attacks e5."),
                    TrapMove("b8c6","2... Nc6","Defends e5 and develops."),
                    TrapMove("f1c4","3. Bc4","The Italian bishop targets f7."),
                    TrapMove("c6d4","3... Nd4!?","The unusual knight move is the trap's bait. It appears to leave e5 undefended."),
                    TrapMove("f3e5","4. Nxe5?","White takes the pawn. This is the mistake: Black gets a forcing queen move."),
                    TrapMove("d8g5","4... Qg5!","The queen attacks the knight on e5 and threatens mate on g2."),
                    TrapMove("e5f7","5. Nxf7?","White forks the queen and rook, but ignores the immediate danger to the king."),
                    TrapMove("g5g2","5... Qxg2","Black takes g2 and keeps the attack alive."),
                    TrapMove("h1f1","6. Rf1","White tries to defend the back rank."),
                    TrapMove("g2e4","6... Qxe4+","A forcing check drives the king-side pieces into awkward squares."),
                    TrapMove("c4e2","7. Be2","White blocks the check."),
                    TrapMove("d4f3","7... Nf3#","The knight delivers smothered checkmate. White's own pieces and king position leave no escape.")
                ),
                result = "Black wins by smothered checkmate: 7...Nf3#.",
                escape = "After 3...Nd4, do not grab e5 automatically. 4.O-O or 4.Nxd4 keeps White safe. The trap only works if White cooperates with 4.Nxe5? and the later greedy 5.Nxf7?.",
                takeaway = "Before taking a loose pawn, check your opponent's forcing replies: checks, captures and threats. A queen sortie can create a mating threat faster than you can win material."
            ),
            TrapLesson(
                id = "legal",
                title = "Légal's Mate",
                opening = "Philidor Defence · C41",
                difficulty = "Intermediate",
                summary = "White appears to hang the queen because the f3-knight is pinned. But the knight can move when the attack on the king is decisive.",
                trigger = "The key error is 5...Bxd1??, accepting the queen. Black must not take it without calculating the mating attack.",
                moves = listOf(
                    TrapMove("e2e4","1. e4","White occupies the centre."),
                    TrapMove("e7e5","1... e5","Black mirrors in the centre."),
                    TrapMove("g1f3","2. Nf3","Develops and attacks e5."),
                    TrapMove("d7d6","2... d6","The Philidor Defence supports e5."),
                    TrapMove("f1c4","3. Bc4","The bishop aims at f7."),
                    TrapMove("c8g4","3... Bg4","Black pins the knight on f3 to the queen on d1."),
                    TrapMove("b1c3","4. Nc3","White develops another piece."),
                    TrapMove("g7g6","4... g6?!","A slow move that allows the tactical idea."),
                    TrapMove("f3e5","5. Nxe5!","White ignores the pin and offers the queen. The threat against f7 is more important."),
                    TrapMove("g4d1","5... Bxd1??","Black takes the queen. This loses to a forced mating sequence."),
                    TrapMove("c4f7","6. Bxf7+","The bishop checks and drives the king away from its shelter."),
                    TrapMove("e8e7","6... Ke7","The king is forced into the centre."),
                    TrapMove("c3d5","7. Nd5#","Checkmate. The bishop and two knights coordinate to cover the king's escape squares.")
                ),
                result = "White checkmates with 7.Nd5# after sacrificing the queen.",
                escape = "After 5.Nxe5!, Black must decline the queen and defend the king. Taking it with 5...Bxd1?? allows the mating attack.",
                takeaway = "A pinned piece is not always truly immobile. Calculate forcing checks and mating threats before deciding that material must be saved."
            ),
            TrapLesson(
                id = "icbm",
                title = "Intercontinental Ballistic Missile (ICBM)",
                opening = "Tennison Gambit · A06 / Scandinavian move order",
                difficulty = "Intermediate · tactical",
                summary = "White gives up material to lure the king onto f7 and g6, then the bishop vacates the d-file so the queen can capture Black's queen.",
                trigger = "The trap needs Black to accept the gambit and then play ...h6??, allowing Nxf7. It is a surprise weapon, not a sound forced win.",
                moves = listOf(
                    TrapMove("g1f3","1. Nf3","White starts with the Réti move order."),
                    TrapMove("d7d5","1... d5","Black takes central space."),
                    TrapMove("e2e4","2. e4","The Tennison Gambit offers the e-pawn."),
                    TrapMove("d5e4","2... dxe4","Black accepts the pawn."),
                    TrapMove("f3g5","3. Ng5","The knight heads toward f7 and h7."),
                    TrapMove("g8f6","3... Nf6","Black develops and attacks the e4-pawn."),
                    TrapMove("d2d3","4. d3","White offers another pawn to open lines and activate the bishop."),
                    TrapMove("e4d3","4... exd3","Black accepts the second pawn."),
                    TrapMove("f1d3","5. Bxd3","The bishop recaptures and points toward the king-side."),
                    TrapMove("h7h6","5... h6??","This pawn move looks like it traps the knight, but it overlooks the sacrifice."),
                    TrapMove("g5f7","6. Nxf7!","The knight jumps into f7, attacking the queen and rook while inviting the king to capture."),
                    TrapMove("e8f7","6... Kxf7","The king takes the knight and steps onto the f-file."),
                    TrapMove("d3g6","7. Bg6+!","The bishop sacrifices itself with check and clears the d-file for White's queen."),
                    TrapMove("f7g6","7... Kxg6","The king captures the bishop, walking onto g6."),
                    TrapMove("d1d8","8. Qxd8","The d-file is clear: White's queen takes Black's queen. The ICBM has landed.")
                ),
                result = "White wins Black's queen for a knight and bishop. This is a queen-winning trap, not a checkmate line.",
                escape = "Black should not play ...h6?? in this position. A calm developing move such as ...Nc6 keeps the king safer and avoids the tactical sequence. If Black declines the gambit earlier, White should simply develop normally.",
                takeaway = "The combination works because the knight and bishop lure the king away while the bishop vacates the queen's file. Always check discovered attacks after a forcing sacrifice."
            ),
            TrapLesson(
                id = "fried-liver",
                title = "Fried Liver Attack",
                opening = "Italian Game · Two Knights Defence · C57",
                difficulty = "Intermediate",
                summary = "White sacrifices a knight on f7 to drag Black's king into the centre and gain a dangerous initiative.",
                trigger = "Black's 5...Nxd5? is the mistake. The safer response is 5...Na5! or 5...b5.",
                moves = listOf(
                    TrapMove("e2e4","1. e4","White claims the centre."),
                    TrapMove("e7e5","1... e5","Black contests it."),
                    TrapMove("g1f3","2. Nf3","Develops and attacks e5."),
                    TrapMove("b8c6","2... Nc6","Defends e5."),
                    TrapMove("f1c4","3. Bc4","The Italian bishop targets f7."),
                    TrapMove("g8f6","3... Nf6","The Two Knights Defence."),
                    TrapMove("f3g5","4. Ng5","White threatens f7 immediately."),
                    TrapMove("d7d5","4... d5","Black counterattacks the bishop and blocks its diagonal."),
                    TrapMove("e4d5","5. exd5","White captures the pawn."),
                    TrapMove("f6d5","5... Nxd5?","The natural recapture is a mistake; Black should prefer ...Na5 or ...b5."),
                    TrapMove("g5f7","6. Nxf7!","A knight sacrifice pulls the king away from castling and attacks key squares."),
                    TrapMove("e8f7","6... Kxf7","Black accepts the sacrifice and exposes the king."),
                    TrapMove("d1f3","7. Qf3+","The queen arrives with check, keeping the king in the centre."),
                    TrapMove("f7e6","7... Ke6","The king steps into the open."),
                    TrapMove("b1c3","8. Nc3","White develops with tempo and keeps the initiative.")
                ),
                result = "White gets a dangerous king hunt and strong compensation. This line is not a forced checkmate against best defence.",
                escape = "Black can avoid the Fried Liver by playing 5...Na5! or 5...b5 after 5.exd5. If Black has already played ...Nxd5, accurate defence is still possible; do not assume the sacrifice automatically wins.",
                takeaway = "When the enemy king loses castling rights, develop with tempo. Checks and threats are often more important than immediately recovering sacrificed material."
            ),
            TrapLesson(
                id = "scholar",
                title = "Scholar's Mate",
                opening = "King's Pawn / Bishop's Opening · C20",
                difficulty = "Beginner",
                summary = "Two pieces target f7. If Black ignores the threat and develops carelessly, White delivers a quick queen mate.",
                trigger = "3...Nf6?? ignores the direct threat to f7. Black must defend f7 or interrupt the queen-bishop battery.",
                moves = listOf(
                    TrapMove("e2e4","1. e4","White opens lines for the queen and bishop."),
                    TrapMove("e7e5","1... e5","Black mirrors."),
                    TrapMove("f1c4","2. Bc4","The bishop targets f7."),
                    TrapMove("f8c5","2... Bc5","Black develops symmetrically."),
                    TrapMove("d1h5","3. Qh5","Queen and bishop both attack f7."),
                    TrapMove("g8f6","3... Nf6??","Black attacks the queen but overlooks the mate threat."),
                    TrapMove("h5f7","4. Qxf7#","The queen captures on f7 with checkmate, protected by the bishop on c4.")
                ),
                result = "White checkmates with 4.Qxf7#.",
                escape = "After 3.Qh5, Black can defend with ...Qe7 or ...Qf6. More generally, develop while watching f7; don't chase the queen if mate is threatened.",
                takeaway = "At the start of every game, notice the f7/f2 squares. They are often defended only by the king, so queen-and-bishop batteries can be dangerous."
            )
        )
    }
}
