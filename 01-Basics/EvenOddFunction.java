import java.util.*;

public class EvenOddFunction {
    
    public static void evenOdd(int n) {
        if (n % 2 == 0) {
            System.out.print(n + " is an Even Number");
        } else {
            System.out.print(n + " is an Odd Number");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();

        evenOdd(n);
    }
}
