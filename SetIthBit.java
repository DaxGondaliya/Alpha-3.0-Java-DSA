import java.util.*;

public class SetIthBit{
    public static int IthBit(int n , int i){
        int BitMask = 1<<i;
        return n | BitMask;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        System.out.print("Enter I th Position : ");
        int i = s.nextInt();
        System.out.print("Set I th Bit is " + IthBit(n,i));
        s.close();
    }
}