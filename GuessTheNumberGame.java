import java.util.Scanner;
import java.util.Random;






@SuppressWarnings("resource")
public class GuessTheNumberGame {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int totalScore = 0;
        boolean playAgain = true;

        System.out.println("=================================");
        System.out.println("     GUESS THE NUMBER GAME");
        System.out.println("=================================");

        while (playAgain) {

            int numberToGuess = random.nextInt(100) + 1; // 1 to 100
            int attemptsLeft = 10;
            boolean guessedCorrectly = false;

            System.out.println("\nI have selected a number between 1 and 100.");
            System.out.println("You have 10 attempts to guess it.");

            while (attemptsLeft > 0) {

                System.out.print("\nEnter your guess: ");
                int userGuess = sc.nextInt();
                attemptsLeft--;

                if (userGuess == numberToGuess) {
                    System.out.println("🎉 Congratulations! You guessed the correct number.");
                    guessedCorrectly = true;

                    int roundScore = attemptsLeft * 10;
                    totalScore += roundScore;

                    System.out.println("Attempts remaining: " + attemptsLeft);
                    System.out.println("Score for this round: " + roundScore);
                    break;
                } 
                else if (userGuess > numberToGuess) {
                    System.out.println("Your guess is TOO HIGH.");
                } 
                else {
                    System.out.println("Your guess is TOO LOW.");
                }

                System.out.println("Attempts left: " + attemptsLeft);
            }

            if (!guessedCorrectly) {
                System.out.println("\n❌ You have used all attempts.");
                System.out.println("The correct number was: " + numberToGuess);
            }

            System.out.println("\nTotal Score: " + totalScore);

            System.out.print("\nDo you want to play another round? (yes/no): ");
            String choice = sc.next();

            if (!choice.equalsIgnoreCase("yes")) {
                playAgain = false;
            }
        }

        System.out.println("\nThank you for playing the Guess the Number Game!");
        sc.close();
    }
}
