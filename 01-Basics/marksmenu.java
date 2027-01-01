import java.util.*;

public class marksmenu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do { // Keep showing the menu until the user enters 0
            
            System.out.print("Enter 1 to enter marks or 0 to stop : ");
            n = sc.nextInt();

            if (n == 1) {
                System.out.print("Enter marks : ");
                int marks = sc.nextInt();
                if (100 >= marks && marks >= 90) {
                    System.out.println("Excellent Performance");
                } else if (89 >= marks && marks >= 60) {
                    System.out.println("Good Performance");
                } else if (59 >= marks && marks >= 0) {
                    System.out.println("Better Performance");
                } else {
                    System.out.println("Invalid Marks Entered : ");
                }
                    
            } else {
                System.out.println("Program Ended");
            }

        } while (n == 1);
    }
}
