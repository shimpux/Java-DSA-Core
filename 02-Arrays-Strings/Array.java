import java.util.*;

public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size = sc.nextInt();

        int[] number = new int[size];
        
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element : ");
            number[i] = sc.nextInt();
        }

        for (int i = 0; i < size; i++) {
            System.out.println("Entered Element at index " + i + " is " + number[i]);
        }
        

    }    
}
