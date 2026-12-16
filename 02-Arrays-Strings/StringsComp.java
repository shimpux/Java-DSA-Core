import java.util.*;

public class StringsComp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first word : ");
        String word1 = sc.next();
        System.out.print("Enter second word : ");
        String word2 = sc.next();

        if (word1.compareTo(word2) == 0) {
            System.out.println("They are same strings.");
        } else {
            System.out.println("They are different strings.");
        }

    }
}
