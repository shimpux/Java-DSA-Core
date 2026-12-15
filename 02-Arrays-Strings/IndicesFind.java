import java.util.*;

public class IndicesFind {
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
        
        System.out.print("Enter the value : ");
        int value = sc.nextInt();

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (number[i][j] == value) {
                    System.out.println(value + " is found at row : " + i + " and column : " + j);
                }   
            }
        }
    }    
}
