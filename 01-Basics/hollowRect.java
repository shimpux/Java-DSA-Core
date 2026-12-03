import java.util.*;

public class hollowRect {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the width of rectangle : ");        
        int n = sc.nextInt();
        System.out.print("Enter the length of rectangle : ");
        int m = sc.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if(i == 1 || j == 1 || i == n || j == m){
                    System.out.print("* ");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }    
    }
}
