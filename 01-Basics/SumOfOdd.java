import java.util.*;

public class SumOfOdd {

    public static void sumOdd(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i = i + 2) {
            sum = sum + i;
        }

        System.out.print("Sum of Odd numbers : " + sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Odd number: ");
        int n = sc.nextInt();

        sumOdd(n);
    }

}
