# Tic Tac Toe – Kotlin + Jetpack Compose

A simple **Tic Tac Toe** Android app built with **Kotlin** and **Jetpack Compose**.  
It shows the current turn, detects winner/draw, and lets you restart the game.

---

## 📱 Screenshots

| Game Screen | New Game | Draw |
|------------|----------|------|
| ![Winner Screen](./screenshots/draw.jpg.jpeg) | ![Empty Board](./screenshots/new-game.jpg.jpeg) | ![Draw Screen](./screenshots/winner-x.jpg.jpeg) |



---

## 🎮 Features

- 3×3 Tic Tac Toe board
- Shows **Turn: X / O**
- Detects **winner** and **draw**
- Disables moves after game over (if implemented)
- **Restart** button to reset the board
- Built fully in **Jetpack Compose**

---

## 🧰 Tech Stack

- **Language:** Kotlin
- **UI:** Jetpack Compose
- **Architecture:** Single–screen state-based UI (Compose `remember` + `mutableStateOf`)
- **IDE:** Android Studio

---

## 🚀 How to Run

1. Clone the repository:

   ```bash
   git clone https://github.com/TheSahilRana/tic-tac-toe-compose.git
   cd tic-tac-toe-compose
   ```

2. Open the project in **Android Studio**:

   - `File` → `Open` → select the project folder  
   - Let Gradle sync finish

3. Run on an emulator or a real device:

   - Choose a device from the device picker  
   - Click **Run ▶**

---

## 📂 Project Structure (important files)

```text
app/
├── src/
│   ├── main/
│   │   ├── AndroidManifest.xml
│   │   ├── java/com/yourpackage/tictactoe/
│   │   │   ├── MainActivity.kt          # Entry point
│   │   │   ├── TicTacToeScreen.kt       # Composable UI (board, text, button)
│   │   │   └── GameLogic.kt             # updateCell(), checkWinner(), resetGame()
│   │   └── res/
│   │       ├── values/
│   │       │   ├── colors.xml
│   │       │   └── themes.xml
│   │       └── drawable/               
├── build.gradle (Project)
└── app/build.gradle (Module)
```

> Your exact file names may differ — adjust them here to match your project.

---

## 🧠 Game Logic (high level)

- Board stored as a list of 9 strings (e.g. `["", "X", "O", ...]`)
- When a cell is tapped:
  - If empty and no winner → place current player symbol
  - Check for winner or draw
  - Switch current player
- Restart button:
  - Clears the board
  - Resets winner and current player

---

## ✅ Future Improvements

- Highlight winning line (row/column/diagonal)
- Single-player mode with basic AI
- Scoreboard for multiple rounds
- Animations when someone wins
- Better colors and typography

---

## 📄 License

This project is for learning purposes.  
You can copy, modify, and use it in your own projects.
