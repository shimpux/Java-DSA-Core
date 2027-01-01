import java.util.*;

public class NumberCounter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter 0 or 1 : ");
        int choice = sc.nextInt();
        // Keep counters outside the loop so the values stay saved
        int positive = 0;
        int negative = 0;
        int zero = 0;

        while (choice == 1) {
            System.out.print("Enter a number : ");
            int number = sc.nextInt();
            if (number > 0) {
                positive++;
            } else if (number < 0) {
                negative++;
            } else {
                zero++;
            }
            System.out.print("Enter 0 or 1 : ");
            choice = sc.nextInt();
        }

        System.out.println("Positive number entered by user : " + positive);
        System.out.println("Negative number entered by user : " + negative);
        System.out.println("Zero entered by user : " + zero);
    }
}
