public class Variable {
    public static void main(String [] args) {
        
        String name = "Shimpu Chaudhari";
        int age = 19;
        double price = 25.25;
        int a = 25;
        int b = 10;

        b = 20;
        name = "Shimpu";

        int sum = a + b;
        int diff = a - b;
        int mul = a * b;
        float div = a / b;

        System.out.println("My name is : " + name);
        System.out.println("My age is : " + age);

        System.out.println("A : " + a + "\nB : " + b);

        System.out.println("Sum is a + b : " + sum);
        System.out.println("Difference is a + b : " + diff);
        System.out.println("Multiplication is a + b: " + mul);
        System.out.println("Division is a + b : " + div);
    }
}
