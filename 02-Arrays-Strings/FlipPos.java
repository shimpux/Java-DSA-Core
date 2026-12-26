import java.util.*;

public class FlipPos {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int n = sc.nextInt();
        System.out.print("Enter a positon : ");
        int pos = sc.nextInt();

        int bitMask = 1 << pos;


        if ((bitMask & n) == 0){
            int newNum1 = bitMask | n;
        System.out.println(newNum1);
    } else {
        int notBitMask = ~(bitMask);
        int newNum2 = notBitMask & n;
        System.out.println(newNum2); 
        }

        
    }    
}
