import java.util.*;

public class TransposeMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows of array : ");
        int rows = sc.nextInt();
        System.out.print("Enter number of cols of array : ");
        int cols = sc.nextInt();

        int[][] number = new int[rows][cols];
        
        for (int i = 0; i < rows; i++) {
            System.out.print("Enter elements with space : ");
            for (int j = 0; j < cols; j++) {
                number[i][j] = sc.nextInt();
            }
        }
        

        System.out.println("\nMartix : ");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(number[i][j] + " ");
            }
            System.out.println();    
        }

        System.out.println("\nTranspose Martix : ");

        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                System.out.print(number[i][j] + " ");
            }
            System.out.println();    
        }
    }    
}
