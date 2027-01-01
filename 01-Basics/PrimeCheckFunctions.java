import java.util.*;

public class PrimeCheckFunctions {
    
    public static void primeCheck(int n) {
        if (n == 1) { // 1 is not prime; stop checking as soon as a divisor is found
            System.out.print("1 is neither prime nor composite");
            return;   
        }

        for (int i = 2; i < n; i++) {
            if (n % i == 0) {
                System.out.print(n + " is not a prime number");
                return;
            }
        }

        System.out.print(n + " is a prime number");

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        primeCheck(n);
    }
}
