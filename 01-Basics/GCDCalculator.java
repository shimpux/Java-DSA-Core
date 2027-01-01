import java.util.*;;

public class GCDCalculator {
    
    public static int gcdCalculate(int a, int b) { // Keep reducing the bigger number until both match to get the GCD
        int gcd = 1;
        for (int i = 1; i <= a && i <= b; i++) {
            if (a % i == 0 && b % i == 0) {
                gcd = i;
            }            
        }

        return gcd;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number : ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number : ");
        int num2 = sc.nextInt();

        int gcd = gcdCalculate(num1, num2);
        System.out.println("GCD is " + gcd);
    }
}
