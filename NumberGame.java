import java.util.Random;
import java.util.Scanner;

/**
 * ╔══════════════════════════════════════════╗
 *  NUMBER GUESSING GAME
 *  Java Console Game | DecodeLabs Project 1
 * ╚══════════════════════════════════════════╝
 *
 * Features:
 *  - Random number generation (1–100)
 *  - High / Low feedback
 *  - Max attempt limit per round
 *  - Multiple rounds support
 *  - Score tracking & final summary
 */
public class NumberGame {

    // ── Game Configuration ───────────────────────────────────────────────────
    static final int MIN_NUMBER    = 1;
    static final int MAX_NUMBER    = 100;
    static final int MAX_ATTEMPTS  = 7;   // attempts per round
    // ─────────────────────────────────────────────────────────────────────────

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random  random  = new Random();

        printBanner();

        int totalRounds  = 0;
        int roundsWon    = 0;
        int totalGuesses = 0;
        boolean playAgain = true;

        while (playAgain) {
            totalRounds++;
            int result = playRound(scanner, random, totalRounds);

            if (result > 0) {           // positive  → number of guesses used (won)
                roundsWon++;
                totalGuesses += result;
                System.out.println("\n  ✅  Correct! You guessed it in " + result + " attempt(s).\n");
            } else {                    // -1 → ran out of attempts (lost)
                System.out.println("\n  ❌  Better luck next time!\n");
            }

            System.out.print("  🔁  Play another round? (yes / no): ");
            String answer = scanner.next().trim().toLowerCase();
            playAgain = answer.equals("yes") || answer.equals("y");
            System.out.println();
        }

        printFinalScore(totalRounds, roundsWon, totalGuesses);
        scanner.close();
    }

    // ── Round Logic ──────────────────────────────────────────────────────────

    /**
     * Plays one round.
     * @return number of guesses if won, -1 if lost.
     */
    static int playRound(Scanner scanner, Random random, int roundNum) {
        int secretNumber = random.nextInt(MAX_NUMBER - MIN_NUMBER + 1) + MIN_NUMBER;
        int attemptsLeft = MAX_ATTEMPTS;
        int guessCount   = 0;

        System.out.println("  ┌─────────────────────────────────────────┐");
        System.out.printf ("  │  ROUND %-3d  │  Guess a number: %d – %d   │%n",
                            roundNum, MIN_NUMBER, MAX_NUMBER);
        System.out.printf ("  │  You have %d attempts per round.         │%n", MAX_ATTEMPTS);
        System.out.println("  └─────────────────────────────────────────┘\n");

        while (attemptsLeft > 0) {
            System.out.printf("  Attempt %d/%d → Enter your guess: ",
                              (MAX_ATTEMPTS - attemptsLeft + 1), MAX_ATTEMPTS);

            // Input validation
            if (!scanner.hasNextInt()) {
                System.out.println("  ⚠️  Invalid input. Please enter a whole number.\n");
                scanner.next(); // consume bad token
                continue;
            }

            int guess = scanner.nextInt();
            guessCount++;
            attemptsLeft--;

            if (guess < MIN_NUMBER || guess > MAX_NUMBER) {
                System.out.printf("  ⚠️  Out of range! Please guess between %d and %d.%n%n",
                                  MIN_NUMBER, MAX_NUMBER);
                attemptsLeft++;  // don't penalise out-of-range
                guessCount--;
                continue;
            }

            if (guess == secretNumber) {
                return guessCount;            // ✅ Won
            } else if (guess < secretNumber) {
                System.out.println("  📈  Too LOW!  Try a higher number.\n");
            } else {
                System.out.println("  📉  Too HIGH! Try a lower number.\n");
            }

            if (attemptsLeft > 0) {
                System.out.println("  Attempts remaining: " + attemptsLeft + "\n");
            }
        }

        // Ran out of attempts
        System.out.println("  💀  No attempts left! The number was: " + secretNumber);
        return -1;                            // ❌ Lost
    }

    // ── UI Helpers ───────────────────────────────────────────────────────────

    static void printBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║        🎯  NUMBER  GUESSING  GAME  🎯        ║");
        System.out.println("  ║──────────────────────────────────────────────║");
        System.out.println("  ║  Guess the secret number between 1 and 100   ║");
        System.out.println("  ║  You have " + MAX_ATTEMPTS + " attempts per round — good luck!  ║");
        System.out.println("  ╚══════════════════════════════════════════════╝");
        System.out.println();
    }

    static void printFinalScore(int rounds, int won, int totalGuesses) {
        int lost = rounds - won;
        double avg = (won > 0) ? (double) totalGuesses / won : 0;
        String grade = grade(won, rounds);

        System.out.println("  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║               🏆  FINAL  SCORE  🏆           ║");
        System.out.println("  ║──────────────────────────────────────────────║");
        System.out.printf ("  ║  Rounds Played : %-28d║%n", rounds);
        System.out.printf ("  ║  Rounds Won    : %-28d║%n", won);
        System.out.printf ("  ║  Rounds Lost   : %-28d║%n", lost);
        System.out.printf ("  ║  Avg Guesses   : %-28s║%n", (won > 0 ? String.format("%.1f", avg) : "N/A"));
        System.out.printf ("  ║  Grade         : %-28s║%n", grade);
        System.out.println("  ╚══════════════════════════════════════════════╝");
        System.out.println("\n  Thanks for playing! Goodbye 👋\n");
    }

    static String grade(int won, int total) {
        if (total == 0) return "N/A";
        double pct = (double) won / total * 100;
        if (pct == 100) return "S  — Perfect! 🌟";
        if (pct >= 75)  return "A  — Excellent! 🥇";
        if (pct >= 50)  return "B  — Good job!  👍";
        if (pct >= 25)  return "C  — Keep going 💪";
        return            "D  — Practice more 📚";
    }
}
