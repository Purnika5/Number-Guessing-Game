import java.util.Scanner;
import java.util.Random;

public class number_guessing_game {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("===============================");
        System.out.println("WELOCME TO NUMBER GUESSING NAME");
        System.out.println("===============================");
        Random random = new Random();
        int random_num = random.nextInt(100) + 1;
        System.out.print("Enter your  Level \\Easy\\Medium\\Hard: ");
        String choice = scanner.nextLine();
        int attempts = 10;
        switch (choice) {
            case "easy":
                attempts = 10;
                System.out.println("You'll have 10 attempts");
                break;
            case "medium":
                attempts = 7;
                System.out.println("You'll have 7 attempts");
                break;
            case "hard":
                attempts = 5;
                System.out.println("You'll have 5 attempts");
                break;
            default:
                System.out.println("Invaild Entry");
                break;
        }
        //System.out.println("The correct number is: " + random_num);

        int guess_number;
        do {
            System.out.print("Guess the Number:");
            guess_number = scanner.nextInt();
            if (guess_number < 1 || guess_number > 100) {
                System.out.println(" Guess the Number b/w (1 to 100)");
                continue;
            } else if (guess_number < random_num) {
                System.out.println("TO LOW: Try again");

            } else if (guess_number > random_num) {
                System.out.println("To HIGH: Try again");
            } else {
                System.out.println("You have guess the correct number YOU WON");
            }
            attempts--;
            System.out.println("Attempts Left " + attempts);

        } while (guess_number != random_num && attempts > 0);
        System.out.println("  ");
        if (attempts == 0 ) {  
            System.out.println("Game Over");
        }

    }

}
