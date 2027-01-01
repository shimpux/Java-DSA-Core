import java.util.*;

public class switchCalci {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number to perform the operation\n 1 - Addition\n 2 - Substraction \n 3 - Multiplication \n 4 - Division \n --> ");
        int number = sc.nextInt();

        System.out.print("Enter the two numbers : ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        switch (number) {
            case 1:
                int sum = a + b;
                System.out.println("Addition : " + sum);
                break;
            case 2:
                int diff = a - b;
                System.out.println("Substracion : " + diff);
                break;
            case 3:
                int mul = a * b;
                System.out.println("Multliplication : " + mul);
                break;
            case 4: // Check for 0 before dividing
                if (b == 0){
                    System.out.println("Error: Cannot divide by zero. ");
                } else {
                    float div = (float) a / b;
                    System.out.println("Division : " + div);
                }
                break;
            default:
                System.out.println("Invalid number , try entering 1, 2, 3, 4.");
        }
    
    }
}
