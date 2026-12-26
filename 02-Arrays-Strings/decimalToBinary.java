import java.util.*;

public class decimalToBinary {
    public static void decToBin(int n) {
        if (n == 0) {
            System.out.println("0");
            return;
        }
        
        if (n < 0) {
            System.out.println("Negative number not supported yet");
            return;
        }
    
        StringBuilder dec = new StringBuilder();
        while (n > 0) {
            dec.append(n % 2);
            n = n / 2;
        }
    System.out.println(dec.reverse());
}

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        
        decToBin(n);
    }
}
