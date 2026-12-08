import java.util.*;

public class ProductUFunction {

    public static int Calculate(int a, int b) {
        return a * b;
    }
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int a = sc.nextInt();
        System.out.print("Enter second number : ");
        int b = sc.nextInt();

        System.out.print("Product of the two numbers : " + Calculate(a, b));
    }
}
