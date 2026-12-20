import java.util.*;

public class SBCharReplace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string : ");
        StringBuilder str = new StringBuilder(sc.next());

        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == 'e') {
                str.setCharAt(i, 'i');
            } 
        }
        System.out.println("String after e replace by i : " + str);

    }
}