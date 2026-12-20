import java.util.*;

public class SBUserName {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a email : ");
        StringBuilder email = new StringBuilder(sc.next());

        for (int i = 0; i < email.length(); i++) {
            if (email.charAt(i) == '@') {
                email.delete(i, email.length());
                break;
            }
        }
        System.out.println("your user name is : " + email);
    }
}
