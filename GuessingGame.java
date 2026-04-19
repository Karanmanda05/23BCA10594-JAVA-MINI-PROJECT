import java.util.*;

public class GuessingGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        int bestScore = Integer.MAX_VALUE;

        boolean playAgain = true;

        while (playAgain) {
            System.out.println("Select Difficulty: ");
            System.out.println("1. Easy (1-50)");
            System.out.println("2. Medium (1-100)");
            System.out.println("3. Hard (1-500)");

            int choice = sc.nextInt();
            int max = 100;
            int attempts = 10;

            switch (choice) {
                case 1: max = 50; attempts = 7; break;
                case 2: max = 100; attempts = 10; break;
                case 3: max = 500; attempts = 15; break;
                default: System.out.println("Invalid choice, default Medium selected.");
            }

            int number = rand.nextInt(max) + 1;
            int guess = 0;
            int tries = 0;

            System.out.println("Guess a number between 1 and " + max);

            while (tries < attempts) {
                guess = sc.nextInt();
                tries++;

                if (guess == number) {
                    System.out.println("🎉 Correct! You guessed in " + tries + " attempts.");

                    if (tries < bestScore) {
                        bestScore = tries;
                        System.out.println("🏆 New Best Score!");
                    }
                    break;
                } else if (guess < number) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }
            }

            if (guess != number) {
                System.out.println("❌ You lost! The number was " + number);
            }

            System.out.println("Play again? (yes/no)");
            String response = sc.next();
            playAgain = response.equalsIgnoreCase("yes");
        }

        System.out.println("Thanks for playing!");
        sc.close();
    }
}