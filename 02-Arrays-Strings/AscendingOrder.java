import java.util.*;

public class AscendingOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter size of array : ");
        int size = sc.nextInt();

        int[] number = new int[size];
        
        for (int i = 0; i < size; i++) {
            System.out.print("Enter element : ");
            number[i] = sc.nextInt();
        }

        boolean isAscending = true; 

        for (int i = 0; i < number.length - 1; i++) {

            if (number[i] > number[i + 1]) {
                isAscending = false;
                break;
            }

        }
        
        if (isAscending == true) {
            System.out.println("The array is sorted in Ascending order");
        } else {
            System.out.println("The array is not sorted in Ascending order");
        }
        

    }    
}