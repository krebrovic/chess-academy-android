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
        Opening("italian", "Italian Game", "White • Open Game", "Beginner", "A classical opening focused on rapid development, central control and pressure on f7.", listOf(
            "e2e4" to "Claim central space and open lines for your bishop and queen.",
            "e7e5" to "Black contests the centre symmetrically.",
            "g1f3" to "Develop a knight and attack the e5-pawn.",
            "b8c6" to "Defend e5 and develop a piece.",
            "f1c4" to "The Italian bishop eyes f7, a naturally sensitive square."
        ), "Castle, develop the queenside knight, and consider d2–d4 when prepared.", "Learn the Fried Liver ideas, but first understand why an early Ng5 can be dangerous and how Black can defend accurately."),

        Opening("spanish", "Spanish Game (Ruy Lopez)", "White • Open Game", "Beginner", "White develops the bishop to b5, increasing pressure on the knight that supports Black's e5-pawn.", listOf(
            "e2e4" to "Take central space and open lines.",
            "e7e5" to "Black occupies the centre.",
            "g1f3" to "Develop and attack e5.",
            "b8c6" to "Defend the e5-pawn.",
            "f1b5" to "The Ruy Lopez: pressure the c6-knight, an important defender of e5."
        ), "Develop calmly, castle, and maintain central pressure. The bishop may retreat, exchange on c6, or support a later d4 push.", "Don't exchange on c6 automatically. Consider whether giving Black the bishop pair and a central pawn structure helps or hurts the position."),

        Opening("london", "London System", "White • Queen's Pawn", "Beginner", "A reliable system for White built around d4, Nf3, Bf4 and a solid centre. It can be played against many Black setups.", listOf(
            "d2d4" to "Claim central space and open the c1-bishop's diagonal.",
            "d7d5" to "Black contests the centre.",
            "c1f4" to "Develop the bishop outside the pawn chain — the key London idea.",
            "g8f6" to "Black develops and controls e4.",
            "e2e3" to "Support the centre and prepare to develop the kingside pieces.",
            "e7e6" to "Black reinforces d5 and opens the dark-squared bishop."
        ), "A common setup is Nf3, Bd3, O-O, Nbd2 and c3. Learn when to play e3/e4 and how to avoid becoming passive.", "Don't play the same setup blindly. Watch for ...c5 and ...Qb6 ideas against b2, and respond to what Black actually does."),

        Opening("scotch", "Scotch Game", "White • Open Game", "Beginner", "White challenges the centre early with d4, often opening the position for active pieces.", listOf(
            "e2e4" to "Take central space.",
            "e7e5" to "Black occupies the centre.",
            "g1f3" to "Develop and attack e5.",
            "b8c6" to "Defend the pawn.",
            "d2d4" to "The Scotch: challenge the centre immediately."
        ), "Develop quickly and use open lines. Pay attention to the central pawn exchanges.", "Do not assume every central capture wins a pawn; calculate recaptures and piece activity."),

        Opening("queens-gambit", "Queen's Gambit", "White • Queen's Pawn", "Beginner", "White challenges Black's central d5-pawn with c4, seeking central influence and piece activity.", listOf(
            "d2d4" to "Occupy the centre and open the c1-bishop.",
            "d7d5" to "Black establishes a central pawn.",
            "c2c4" to "Challenge d5. This is the Queen's Gambit."
        ), "If Black accepts, White usually seeks central control and development rather than simply winning the c-pawn.", "The Queen's Gambit is not a forced pawn win: learn why ...e6 or ...c6 supports the centre."),

        Opening("sicilian", "Sicilian Defense", "Black • Semi-Open Game", "Beginner", "Black answers 1.e4 with ...c5, fighting for the centre asymmetrically and creating chances for active counterplay.", listOf(
            "e2e4" to "White takes central space.",
            "c7c5" to "The Sicilian: Black attacks d4 from the flank instead of mirroring ...e5.",
            "g1f3" to "White develops and prepares d4.",
            "d7d6" to "Black supports e5 and keeps a flexible pawn structure.",
            "d2d4" to "White challenges the centre.",
            "c5d4" to "Black exchanges the c-pawn for White's d-pawn.",
            "f3d4" to "White recaptures with a developed knight."
        ), "Black often plays ...Nf6, ...a6 or ...Nc6, then develops the bishop and castles. The resulting pawn structures matter more than memorising one move order.", "The Sicilian is a family of openings: Dragon, Najdorf, Classical and Scheveningen setups have different plans. Don't treat every ...c5 position as identical."),

        Opening("caro-kann", "Caro-Kann Defense", "Black • Semi-Open Game", "Beginner", "Black supports ...d5 with ...c6, aiming for a sound centre and a solid position.", listOf(
            "e2e4" to "White occupies the centre.",
            "c7c6" to "Black prepares ...d5 while keeping the c-pawn flexible.",
            "d2d4" to "White builds a strong pawn centre.",
            "d7d5" to "Black challenges e4 directly.",
            "b1c3" to "White develops and supports e4.",
            "d5e4" to "Black captures the e4-pawn.",
            "c3e4" to "White recaptures; Black has achieved the basic Caro-Kann structure."
        ), "Develop the light-squared bishop actively, then develop the knights and castle. Learn the Classical, Advance and Exchange structures.", "Don't assume the Caro-Kann is passive. Black often gets a healthy structure and clear plans, but must solve development and piece activity."),

        Opening("french", "French Defense", "Black • Semi-Open Game", "Beginner", "Black challenges White's centre with ...e6 and ...d5, often creating a strategic battle around the pawn chain.", listOf(
            "e2e4" to "White claims the centre.",
            "e7e6" to "Black prepares ...d5 and opens the dark-squared bishop.",
            "d2d4" to "White builds the classical pawn centre.",
            "d7d5" to "Black strikes at e4.",
            "b1c3" to "White develops and supports e4.",
            "f8b4" to "The Winawer: Black pins the c3-knight and increases pressure on e4."
        ), "Black typically attacks the base of White's pawn chain with ...c5 and develops the queenside pieces. Understand the light-squared bishop problem and how to activate it.", "The French is not just a locked centre. Timing ...c5 and ...f6 is critical; premature pawn breaks can leave weaknesses."),

        Opening("queens-gambit-declined-slav", "Slav Defense", "Black • Queen's Pawn", "Beginner", "Black supports d5 with ...c6, keeping the c8-bishop's diagonal open — a key difference from many Queen's Gambit Declined setups.", listOf(
            "d2d4" to "White takes central space.",
            "d7d5" to "Black occupies the centre.",
            "c2c4" to "White challenges d5 with the Queen's Gambit.",
            "c7c6" to "The Slav: support d5 while preserving the c8-bishop's development.",
            "g1f3" to "White develops and supports the centre.",
            "g8f6" to "Black develops and pressures e4."
        ), "Black develops the bishop before ...e6 when useful, then completes development and contests the centre with ...dxc4 or ...e6 depending on the position.", "Don't cling to the d5-pawn at all costs. Sometimes giving it up temporarily is the easiest way to finish development."),

        Opening("kings-indian", "King's Indian Defense", "Black • Indian Defense", "Intermediate", "Black allows White a broad centre, then prepares to challenge it with ...e5 or ...c5.", listOf(
            "d2d4" to "White occupies the centre.",
            "g8f6" to "Black develops and controls e4.",
            "c2c4" to "White expands and supports d5.",
            "g7g6" to "Black prepares a fianchetto.",
            "b1c3" to "White develops and supports the centre.",
            "f8g7" to "The bishop becomes active on the long diagonal."
        ), "Complete the fianchetto, castle, and choose a central break. Many King's Indian positions feature opposite-side play and a race of attacks.", "The King's Indian gives White space. Black must challenge the centre at the right moment; passive waiting often leaves White with a lasting advantage.")
    )
}
