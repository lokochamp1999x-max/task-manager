import java.util.Random;
import java.util.Scanner;

public class GuessNumber {
    public static void main(String[] args) {
        Random rand = new Random();
        int number = rand.nextInt(100) + 1;
        Scanner sc = new Scanner(System.in);
        int attempts = 0;
        int userNumber;
        while (attempts < 7) {
            System.out.println("Please enter a number between 1 and 100");
            userNumber = sc.nextInt();
            if (userNumber < 1 || userNumber > 100) {
                System.out.println("Wrong number");
                continue;
            }
            if (userNumber == number) {
                System.out.println("Congratulations! You have guessed the number!");
                break;
            } else {
                if (userNumber > number) {
                    System.out.println("Your number is greater than the number!");
                } else {
                    System.out.println("Your number is less than the number!");
                }
                attempts++;
                System.out.println("We have: " + (7 - attempts) + " attempts.");
            }
        }
        sc.close();
    }
}
