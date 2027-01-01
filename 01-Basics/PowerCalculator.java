import java.util.*;

public class PowerCalculator {

    public static int calculatePower(int base, int power) {
        int result = 1; // Start result at 1 so power 0 gives 1

        for (int i = 1; i <= power; i++) {
            result = result * base;
        }

        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter base : ");
        int base = sc.nextInt();
        System.out.print("Enter power : ");
        int power = sc.nextInt();
        
        int pow = calculatePower(base, power);
        System.out.println(base + " to the power " + power + " is " + pow);
    }
     
}
