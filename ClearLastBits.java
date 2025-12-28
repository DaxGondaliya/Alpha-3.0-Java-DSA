import java.util.*;

public class ClearLastBits{
    public static int ClearBits(int n , int  i){
        //Here (~0) is also (-1)
        int BitMask = (~0)<<i;
        return n & BitMask;


        //another way
        // for(int j=0 ; j<i ; j++){
        //     int BitMask = 1<<j;
        //     n = n^BitMask;
        // }
        // return n;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        System.out.print("Enter I th Position : ");
        int  i = s.nextInt();
        System.out.print("Clear Last Bits are " + ClearBits(n,i));
        s.close();
    }
}