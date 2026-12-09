import java.util.*;

public class CircumferenceCircle {
    
    public static double getCircumference(int r) {
        double pi = 3.14;
        double circleCircumference = 2 * pi * r;
        return circleCircumference;
        
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print(" Enter radius of the circle : ");
        int r = sc.nextInt();

        double ans = getCircumference(r);
        System.out.println("Circumference of the circle is : " + ans);

    }
}
