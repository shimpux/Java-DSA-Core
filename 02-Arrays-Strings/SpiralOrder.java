import java.util.*;

public class SpiralOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows of array : ");
        int rows = sc.nextInt();
        System.out.print("Enter number of cols of array : ");
        int cols = sc.nextInt();

        int[][] matrix = new int[rows][cols];
        
        System.out.print("Enter elements with space : ");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }

        System.out.println("Your Matrix is : ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
        
        System.out.println("Spiral Order Of the Martrix is : ");
        int row_start = 0;
        int row_end = rows - 1;
        int cols_start = 0;
        int cols_end = cols - 1;
        
        while (row_start <= row_end && cols_start <= cols_end) {
            
            for (int col = cols_start; col <= cols_end; col++) {
                System.out.print(matrix[row_start][col] + " ");
            }
            row_start++;
            
            for (int row = row_start; row <= row_end; row++) {
                System.out.print(matrix[row][cols_end] + " ");
            }
            cols_end--;

            for (int col = cols_end; col >= cols_start; col--) {
                System.out.print(matrix[row_end][col] + " ");
            }
            row_end--;

            for (int row = row_end; row >= row_start; row--) {
                System.out.print(matrix[row][cols_start] + " ");
            }
            cols_start++;

        }
    }    
}
