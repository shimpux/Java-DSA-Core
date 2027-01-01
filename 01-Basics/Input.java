import java.util.*;

public class Input {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        System.out.println("My name is : " + name);

        sc.nextLine(); // // nextInt() leaves the Enter key (\n), so add one extra nextLine() before reading text
        String bio = sc.nextLine();
        System.out.println(bio);

        
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = a + b;
        System.out.println("Sum of two numbers : " + sum);

    }
}
