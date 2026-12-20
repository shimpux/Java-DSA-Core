import java.util.*;

public class SBArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size = sc.nextInt();

        StringBuilder[] arr = new StringBuilder[size];
        int totLength = 0;

        for (int i = 0; i < size; i++) {
            System.out.print("Enter a word : ");
            arr[i] = new StringBuilder(sc.next());
            totLength += arr[i].length();
        }

        System.out.println("Total length : " + totLength);
    }
}

