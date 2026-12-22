
import java.util.Scanner;

public class integerChecker {
    public static void main(String[] args) {

        // Input from user
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
         System.out.println(n);

        if (n < 0) {
            System.out.println("Entered number is negative");
        } else if (n == 0) {
            System.out.println("Entered number is zero");
        } else {
            System.out.println("Entered number is positive");
        }

        sc.close();
    }
}
