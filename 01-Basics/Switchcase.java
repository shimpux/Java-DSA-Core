import java.util.*;

public class Switchcase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (1, 2, 3): ");

        int number = sc.nextInt();

        switch (number) {
            case 1:
                System.out.println("Hello");
                break;
            case 2:
                System.out.println("Namaste");
                break;
            case 3:
                System.out.println("Hola");
                break;
            default:
                System.out.println("Invalid number , try entering 1, 2, 3.");
        }

    }
}
