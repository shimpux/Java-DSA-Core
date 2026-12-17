import java.util.*;

public class StringArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size = sc.nextInt();

        String[] arr = new String[size];
        int totLength = 0;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter a word : ");
            arr[i] = sc.next();
            totLength += arr[i].length();
        }

        System.out.println("Total length : " + totLength);
    }
}
