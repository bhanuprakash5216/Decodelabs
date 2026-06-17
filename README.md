# DecodeLabs Project 1: Number Guessing Game 🎯

A sleek, console-based Java game where players guess a randomly generated number within a configured range. It keeps track of round stats, score percentages, and awards a final rank grade.

---

## 🌟 Key Features

- **Random Number Generation**: Dynamically generates a random number in the range `1` to `100` using standard Java utilities.
- **Smart Feedback**: Guides the user by indicating if their guess is too high or too low.
- **Attempt Limits**: Implements a maximum attempt threshold per round to add excitement.
- **Input Validation**: Safely handles non-integer entries and out-of-range guesses without losing attempts.
- **Multi-Round Play**: Allows users to play multiple rounds in one session.
- **Score Tracking & Grading**: Displays statistics at the end of the session, including total rounds, rounds won/lost, average attempts per won round, and a grading summary (S, A, B, C, D).

---

## 🚀 How to Run

Ensure you have the Java SE Development Kit (JDK) installed.

### 1. Compile the program
Run this command in your terminal:
```bash
javac NumberGame.java
```

### 2. Run the program
Execute the compiled class:
```bash
java NumberGame
```

---

## ⚙️ Game Configurations

You can modify game settings directly at the top of the [NumberGame.java](file:///c:/Users/ACER/OneDrive/Documents/decodelabs/NumberGame.java) file:
```java
static final int MIN_NUMBER    = 1;
static final int MAX_NUMBER    = 100;
static final int MAX_ATTEMPTS  = 7;
```

---

## 🏆 Rank Table

Your performance is graded at the end of all rounds based on the win rate:

| Win Percentage | Grade | Description |
| :--- | :---: | :--- |
| **100%** | **S** | Perfect! 🌟 |
| **75% - 99%** | **A** | Excellent! 🥇 |
| **50% - 74%** | **B** | Good job! 👍 |
| **25% - 49%** | **C** | Keep going 💪 |
| **0% - 24%** | **D** | Practice more 📚 |
