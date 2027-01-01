import java.util.*;

public class Fibonacci {
    
    public static void fibonacci(int n) {
        int a = 0;
        int b = 1;
        System.out.print(a + " " + b);
        for (int i = 3; i <= n; i++) { 
            int next = a + b;
            System.out.print(" " + next);
            a = b; // Always update a = b first, then b = next
            b = next;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        fibonacci(n);
    }
}
