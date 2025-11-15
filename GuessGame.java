// GuessGame.java
// Recursive number guessing game demonstrating base and recursive cases.

import java.util.Scanner;

public class GuessGame {

    /**
     * Recursively guesses the number.
     * @param low  lowest possible number
     * @param high highest possible number
     * @param sc   shared Scanner for user input
     */
    public static void guessNumber(int low, int high, Scanner sc) {
        int mid = (low + high) / 2;
        System.out.print("Is your number " + mid + "? (h=too high, l=too low, y=yes): ");
        char response = sc.next().toLowerCase().charAt(0);

        // Base case: guessed correctly
        if (response == 'y') {
            System.out.println("I found your number! It was " + mid + ".");
        }
        // Recursive case #1: guess is too high → search lower half
        else if (response == 'h') {
            guessNumber(low, mid - 1, sc);
        }
        // Recursive case #2: guess is too low → search upper half
        else if (response == 'l') {
            guessNumber(mid + 1, high, sc);
        }
        // Input validation
        else {
            System.out.println("Please enter h, l, or y.");
            guessNumber(low, high, sc);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Think of a number between 1 and 100. I'll try to guess it!");
        guessNumber(1, 1000, sc);
        sc.close();
    }
}