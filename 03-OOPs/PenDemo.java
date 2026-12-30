import java.util.*;

class Pen {
    String color;
    String type;

    public void penColor() {
        System.out.println("Pen colour is : " + this.color);
    }

    public void penType() {
        System.out.println("Pen type is : " + this.type);
    }
}


public class PenDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Pen pen1 = new Pen();
        System.out.print("Enter pen colour : ");
        pen1.color = sc.next();
        System.out.print("Enter pen type : ");
        pen1.type = sc.next();
        pen1.penColor();
        pen1.penType();
    }

}