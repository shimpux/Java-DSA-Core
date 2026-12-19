import java.util.*;;

public class StringBuilderDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string : ");
        String name = sc.next();
        StringBuilder string1 = new StringBuilder(name);
        System.out.println("Entered String : " + string1);

        System.out.println("Character at index 0 : " + string1.charAt(0));

        string1.setCharAt(0, 'S');
        System.out.println("Character at index 0 is replaced by S : " + string1);
        
        string1.insert(2, 'n');
        System.out.println("n is inserted at index 2 : " + string1);
        
        string1.delete(2, 3);
        System.out.println("deleted the inserted n : " + string1);

        string1.append('i');
        System.out.println("Append i int the string : " + string1);

        System.out.println("Length of the string is : " + string1.length());
    }
}
