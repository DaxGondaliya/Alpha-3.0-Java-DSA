import java.util.*;

public class GetIthBit{
    public static int IthBit(int n , int i){
        int BitMask = 1<<i;
        if((n & BitMask) == 0){
            return 0;
        }
        else{
            return 1;
        }
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        System.out.print("Enter I th Position : ");
        int  i = s.nextInt();
        System.out.print("I th Bit is " + IthBit(n,i));
    }
}