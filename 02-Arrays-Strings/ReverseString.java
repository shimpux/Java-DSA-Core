import java.util.*;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string : ");
        String str = sc.next();

        StringBuilder string1 = new StringBuilder(str);

        for (int i = 0; i < string1.length() / 2; i++) {
            int front = i;
            int back = string1.length() - 1 - i;

            char frontChar = string1.charAt(front);
            char backChar = string1.charAt(back);

            string1.setCharAt(front, backChar);
            string1.setCharAt(back, frontChar);

        }
        
        System.out.println("Reverse String is : " + string1);
    }
}
