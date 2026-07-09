import java.util.Random;
import java.util.Scanner;

public class Task4_NumberGuessingGame {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();
        boolean playAgain = true;

        
        System.out.println("          Number Guessing Game");
       

        while (playAgain) {
            int lowerBound = 1;
            int upperBound = 100;
            int numberToGuess = lowerBound + random.nextInt(upperBound - lowerBound + 1);
            int attempts = 0;
            boolean guessedCorrectly = false;

            System.out.println("\nI'm thinking of a number between " + lowerBound + " and " + upperBound + ".");

            while (!guessedCorrectly) {
                System.out.print("Enter your guess: ");

                try {
                    int guess = Integer.parseInt(sc.nextLine().trim());
                    attempts++;

                    if (guess < lowerBound || guess > upperBound) {
                        System.out.println("Please guess a number within the range " + lowerBound + "-" + upperBound + ".");
                    } else if (guess < numberToGuess) {
                        System.out.println("Too low! Try again.");
                    } else if (guess > numberToGuess) {
                        System.out.println("Too high! Try again.");
                    } else {
                        guessedCorrectly = true;
                        System.out.println("Congratulations! You guessed it in " + attempts + " attempt(s).");
                    }

                } catch (NumberFormatException e) {
                    System.out.println("Invalid input! Please enter a whole number.");
                }
            }

            System.out.print("\nDo you want to play again? (yes/no): ");
            String again = sc.nextLine().trim().toLowerCase();
            if (!again.equals("yes") && !again.equals("y")) {
                playAgain = false;
            }
        }

        System.out.println("\nThanks for playing the Number Guessing Game!");
        sc.close();
    }
}
