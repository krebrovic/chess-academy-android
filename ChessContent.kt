package com.example.chessacademy.data

data class Opening(
    val id: String,
    val name: String,
    val family: String,
    val difficulty: String,
    val description: String,
    val moves: List<Pair<String, String>>,
    val plan: String,
    val trap: String
)

object ChessContent {
    val openings = listOf(
        Opening("italian", "Italian Game", "Open Game", "Beginner", "A classical opening focused on rapid development, central control and pressure on f7.", listOf(
            "e2e4" to "Claim central space and open lines for your bishop and queen.",
            "e7e5" to "Black contests the centre symmetrically.",
            "g1f3" to "Develop a knight and attack the e5-pawn.",
            "b8c6" to "Defend e5 and develop a piece.",
            "f1c4" to "The Italian bishop eyes f7, a naturally sensitive square."
        ), "Castle, develop the queenside knight, and consider d2–d4 when prepared.", "Learn the Fried Liver ideas, but first understand why an early Ng5 can be dangerous and how Black can defend accurately."),
        Opening("scotch", "Scotch Game", "Open Game", "Beginner", "White challenges the centre early with d4, often opening the position for active pieces.", listOf(
            "e2e4" to "Take central space.", "e7e5" to "Black occupies the centre.", "g1f3" to "Develop and attack e5.", "b8c6" to "Defend the pawn.", "d2d4" to "The Scotch: challenge the centre immediately."
        ), "Develop quickly and use open lines. Pay attention to the central pawn exchanges.", "Do not assume every central capture wins a pawn; calculate recaptures and piece activity."),
        Opening("danish", "Danish Gambit", "Gambit", "Intermediate", "An ambitious gambit where White offers central pawns for rapid development and open diagonals.", listOf(
            "e2e4" to "Open lines and claim the centre.", "e7e5" to "Black mirrors White.", "d2d4" to "Offer a central pawn to open the game.", "e5d4" to "Black accepts the pawn.", "c2c3" to "Offer another pawn to accelerate development."
        ), "Development and initiative are the compensation. If the attack fades, the material deficit matters.", "Study accepted and declined lines; Black can often defend by returning material at the right moment."),
        Opening("queens-gambit", "Queen's Gambit", "Closed Game", "Beginner", "White challenges Black's central d5-pawn with c4, seeking central influence and piece activity.", listOf(
            "d2d4" to "Occupy the centre and open the c1-bishop.", "d7d5" to "Black establishes a central pawn.", "c2c4" to "Challenge d5. This is the Queen's Gambit."
        ), "If Black accepts, White usually seeks central control and development rather than simply winning the c-pawn.", "The Queen's Gambit is not a forced pawn win: learn why ...e6 or ...c6 supports the centre.")
    )
}
