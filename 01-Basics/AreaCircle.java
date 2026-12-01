import java.util.*;

public class AreaCircle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        final float pi = 3.14f;
        System.out.print("Enter radius of the Circle : ");
        float radius = sc.nextFloat();

        float area = pi * (radius * radius);
        System.out.println("Area of the Circle is : " + area);



    }
}
