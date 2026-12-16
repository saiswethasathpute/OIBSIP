# Number Guessing Game (Java)

A console-based Number Guessing Game built in Java for the **Oasis Infobyte (OIBSIP) Java Development Internship — Task 2**.

## Features
- **Random Number Generation:** Generates a secret integer within the active difficulty range using `java.util.Random`.
- **Difficulty Levels:**
  - **Easy:** 1–50 (10 attempts)
  - **Medium:** 1–100 (7 attempts)
  - **Hard:** 1–200 (5 attempts)
- **Live Feedback & Attempt Tracking:** Displays `"Too High!"`, `"Too Low!"`, or `"Correct!"` after every guess alongside current and remaining attempts.
- **Input Validation:** Handles non-numeric and out-of-range entries gracefully without penalizing attempts.
- **Multi-Round Scoreboard:** Tracks rounds played, rounds won, and attempts taken per round with a "Play Again" loop.

## How to Run
1. Compile the program:
   ```bash
   javac NumberGuessingGame.java
