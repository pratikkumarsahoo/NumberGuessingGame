import java.util.Random;
import java.util.Scanner;

public class NumberGuessingGame {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // Generate a random number between 1 and 100
        int randomNumber = random.nextInt(100) + 1;
        int attempts = 0;
        int userGuess = 0;

        System.out.println("🎮 Welcome to the Number Guessing Game!");
        System.out.println("I'm thinking of a number between 1 and 100.");
        System.out.println("Try to guess it!");

        // Loop until the user guesses the correct number
        while (userGuess != randomNumber) {
            System.out.print("Enter your guess: ");
            
            // Validate input
            if (!scanner.hasNextInt()) {
                System.out.println("❌ Invalid input! Please enter a number.");
                scanner.next(); // clear invalid input
                continue;
            }

            userGuess = scanner.nextInt();
            attempts++;

            if (userGuess < randomNumber) {
                System.out.println("📉 Too low! Try again.");
            } else if (userGuess > randomNumber) {
                System.out.println("📈 Too high! Try again.");
            } else {
                System.out.println("✅ Congratulations! You guessed the correct number!");
                System.out.println("🎯 The number was: " + randomNumber);
                System.out.println("🔢 You guessed it in " + attempts + " attempts.");
            }
        }

        scanner.close();
    }
}
