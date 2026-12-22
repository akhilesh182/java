
import java.util.Scanner;

public class guessTheNumber {
    public static void main(String[] args) {

        int n = 762;
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("Guess the number:");
            int guess = sc.nextInt();

            if (n == guess) {

                System.out.println("Won the game!");
                break;

            } else if (n > guess) {

                System.out.println("Our number is greater. Try again!");

            } else if (n < guess) {

                System.out.println("Decrease your number? No, increase your number!");

            }
        }

        sc.close();
    }
}
