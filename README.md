# Chess Academy — Android starter project

A fully local-first native Android application foundation built with Kotlin and Jetpack Compose.

## Current starter functionality

- Native Compose dashboard and bottom navigation
- Opening catalogue: Italian Game, Scotch Game, Danish Gambit and Queen's Gambit
- Lesson move stepping (next/back) with a rendered chessboard
- Beginner-oriented opening plans and trap-awareness notes
- Local lesson-completion count stored with Android SharedPreferences
- No account, server, hosting, network permission or runtime internet dependency

## Important implementation status

This is the first foundation milestone, not the finished chess academy. The lesson board currently replays the curated UCI moves visually; it does **not yet** validate arbitrary legal moves, special moves (castling, en passant, promotion), or engine evaluations. The next milestone must replace the lightweight board replay with a proper chess rules library and add verified FEN/PGN content. Tactics, spaced repetition, Stockfish and import/export are not implemented yet.

## Build

1. Install Android Studio (current stable) with Android SDK Platform 35 and a JDK supported by Android Gradle Plugin 8.7.3.
2. Open this folder (`chess-academy`) in Android Studio.
3. Allow Gradle sync to download the Android Gradle Plugin and AndroidX Compose dependencies. This initial setup requires internet access; the installed app itself has no network permission and is designed to run offline.
4. Run the `app` configuration on an Android device (minSdk 26 / Android 8.0).
5. To create an APK: **Build → Build Bundle(s) / APK(s) → Build APK(s)**.

The APK is normally produced at `app/build/outputs/apk/debug/app-debug.apk`.

## Package

`com.example.chessacademy`

## Next engineering milestones

1. Integrate a proper chess rules implementation and legal-move UI.
2. Add verified opening trees with FEN snapshots and branching opponent responses.
3. Add a local Stockfish engine (including appropriate license notices and ABI packaging).
4. Add SQLite/Room storage and spaced-repetition scheduling.
5. Add tactical, middlegame and endgame exercise packs.
6. Add PGN import and local game review.
