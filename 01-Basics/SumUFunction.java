import java.util.*;

public class SumUFunction {

    public static int Calculate(int a, int b) {
        int sum = a + b;
        return sum;
    }
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = sc.nextInt();
        System.out.print("Enter second number : ");
        int b = sc.nextInt();

        int sum = Calculate(a, b);
        System.out.print("Sum of the two numbers : " + sum);
    }
}
