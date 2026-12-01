import java.util.*;

public class Nestedif {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println("A = " + a + "\nB = " + b);

        if (a == b) {
            System.out.println("A is equal to B");
        } else if (a > b) {
            System.out.println("A is greater than B");
        } else {
            System.out.println("A is smaller than B");
        }
    }
}
