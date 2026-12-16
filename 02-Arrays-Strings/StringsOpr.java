import java.util.*;

public class StringsOpr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your first name : ");
        String firstName = sc.next();
        System.out.print("Enter your last name : ");
        String lastName = sc.next();
        
        String fullName = firstName + " " + lastName;
        System.out.println(fullName);
        System.out.println("Full Name length: " + fullName.length());
        
        for (int i = 0; i < fullName.length(); i++) {
            System.out.println(fullName.charAt(i));
        }

        System.out.println(fullName.substring(firstName.length() + 1, fullName.length()));
    }
}
