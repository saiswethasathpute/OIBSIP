import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int round = 0;
        int roundsWon = 0;
        int totalAttemptsAcrossWins = 0;
        boolean playAgain = true;

        System.out.println("==========================================");
        System.out.println("   WELCOME TO THE NUMBER GUESSING GAME    ");
        System.out.println("==========================================");

        while (playAgain) {
            round++;
            int maxRange = 100;
            int maxAttempts = 7;
            String difficultyLabel = "Medium";

            // Difficulty Selection (Bonus Feature)
            System.out.println("\n--- Round " + round + " Setup ---");
            System.out.println("Select Difficulty Level:");
            System.out.println("1. Easy   (Range: 1 - 50,  Max Attempts: 10)");
            System.out.println("2. Medium (Range: 1 - 100, Max Attempts: 7)");
            System.out.println("3. Hard   (Range: 1 - 200, Max Attempts: 5)");
            System.out.print("Enter choice (1-3, default 2): ");

            String diffInput = scanner.nextLine().trim();
            switch (diffInput) {
                case "1":
                    maxRange = 50;
                    maxAttempts = 10;
                    difficultyLabel = "Easy";
                    break;
                case "3":
                    maxRange = 200;
                    maxAttempts = 5;
                    difficultyLabel = "Hard";
                    break;
                default:
                    maxRange = 100;
                    maxAttempts = 7;
                    difficultyLabel = "Medium";
                    break;
            }

            int targetNumber = random.nextInt(maxRange) + 1;
            int attemptsUsed = 0;
            boolean guessedCorrectly = false;

            System.out.println("\n[" + difficultyLabel + " Mode] I have picked a number between 1 and " + maxRange + ".");
            System.out.println("You have " + maxAttempts + " attempts to guess it!");

            while (attemptsUsed < maxAttempts) {
                int remaining = maxAttempts - attemptsUsed;
                System.out.print("\nAttempt " + (attemptsUsed + 1) + "/" + maxAttempts
                        + " (" + remaining + " left) — Enter your guess: ");

                String rawGuess = scanner.nextLine().trim();
                int guess;

                try {
                    guess = Integer.parseInt(rawGuess);
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter a valid integer.");
                    continue;
                }

                if (guess < 1 || guess > maxRange) {
                    System.out.println("Out of bounds! Please guess a number between 1 and " + maxRange + ".");
                    continue;
                }

                attemptsUsed++;

                if (guess == targetNumber) {
                    System.out.println("Correct! You guessed the number " + targetNumber
                            + " in " + attemptsUsed + " attempt(s)!");
                    guessedCorrectly = true;
                    roundsWon++;
                    totalAttemptsAcrossWins += attemptsUsed;
                    break;
                } else if (guess > targetNumber) {
                    System.out.println("Too High!");
                } else {
                    System.out.println("Too Low!");
                }
            }

            if (!guessedCorrectly) {
                System.out.println("\nYou Lost! You ran out of attempts. The secret number was: " + targetNumber);
            }

            // Round & Score Summary
            System.out.println("\n--- Score Summary ---");
            if (guessedCorrectly) {
                System.out.println("Round " + round + " — guessed in " + attemptsUsed + " attempt(s)");
            } else {
                System.out.println("Round " + round + " — failed (0 points)");
            }
            System.out.println("Total Rounds Played: " + round + " | Rounds Won: " + roundsWon
                    + " | Total Attempts in Wins: " + totalAttemptsAcrossWins);

            // Play Again Prompt
            System.out.print("\nDo you want to play again? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            playAgain = response.equals("yes") || response.equals("y");
        }

        System.out.println("\nThanks for playing! Final Score: " + roundsWon + "/" + round + " rounds won.");
        scanner.close();
    }
}
