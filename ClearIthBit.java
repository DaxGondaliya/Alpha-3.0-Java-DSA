import java.util.*;

public class ClearIthBit{
    public static int IthBit(int n , int i){
        int BitMask = 1<<i;
        return n^BitMask;

        //another way
        // int BitMask = ~(1<<i);
        // return n&BitMask;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter  Number : ");
        int n = s.nextInt();
        System.out.print("Enter I th Position : ");
        int i = s.nextInt();
        System.out.print("Clear I th Bit is " + IthBit(n,i));
        s.close();
    }
}