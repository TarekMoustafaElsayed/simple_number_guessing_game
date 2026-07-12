package simple_number_guessing_game;

import java.util.Random;
import java.util.Scanner;

public class numberGuessingGame {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        // random number between 1 and 100
        
        int randomNumber = random.nextInt(100) + 1;

        int lives = 10;
        boolean correctGuess = false;

        System.out.println("Welcome to my simple number guessing game :)");
        System.out.println("Take a guess between number 1 and number 100");
        System.out.println("You have " + lives + " lives to guess it!");

        for (int i = 1; i <= lives; i++) {

            System.out.print("\nLive number " + i + " out of " + lives + " lives - Please enter your guess: ");

            // non-number
            if (!scanner.hasNextInt()) {
                System.out.println("Excuse me! enter a valid number please");
                scanner.next(); // Remove
                i--; // not count
                continue;
            }

            int guess = scanner.nextInt();

            // numbers outside the range
            if (guess < 1 || guess > 100) {
                System.out.println("Please enter a number between 1 and 100.");
                i--; // not count
                continue;
            }

            // guess check
            if (guess == randomNumber) {
                System.out.println("\nCongratulations! You win!");
                correctGuess = true;
                break;
            } 
            else if (guess > randomNumber) {
                System.out.println("Too high!");
            } 
            else {
                System.out.println("Too low!");
            }

            System.out.println("Remaining lives: " + (lives - i));
        }

        // user runs out of lives
        if (!correctGuess) {
            System.out.println("\nGame Over! you lose!");
            System.out.println("The number was: " + randomNumber);
        }

        scanner.close();
    }
}
