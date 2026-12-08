import java.util.*;

public class Factorial {

    public static void printFactorial(int n) {
        
        if (n < 0) {
            System.out.println("Invalid Number");
        }

        int Factorial = 1;

        for (int i = n; i >= 1; i--) {
            Factorial = Factorial * i;
        }
    System.out.print("Factorial of " + n + " is :" + Factorial);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        printFactorial(n);

    }
    
}
