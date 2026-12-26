import java.util.*;

public class binaryToDecimal {
    public static void binToDec(int n) {
        if (n < 0) {
            System.out.println("Negative number not supported yet");
            return;
        }
        int decimal = 0;
        int power = 1;
        while (n > 0) {
            int lastDigit = n % 10;
            decimal += lastDigit * power;
            power *= 2;
            n /= 10;
        }
        System.out.println(decimal);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a binary number : ");
        int n = sc.nextInt();
        
        binToDec(n);
    }
}
