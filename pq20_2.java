import java.util.*;

public class pq20_2{

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter A and B : ");
        int a = s.nextInt();
        int b = s.nextInt();
        System.out.println("Before Swap A = " + a + " B = " + b);

        //using Bit Manipulation
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        //another way
        //using Arithmetic 
        // a = a + b;
        // b = a - b;
        // a = a - b;

        System.out.print("After Swap A = " + a + " B = " + b);
    }
}