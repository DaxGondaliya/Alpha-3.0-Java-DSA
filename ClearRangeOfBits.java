import java.util.*;

public class ClearRangeOfBits{
    public static int ClearRange(int n , int i , int j){
        int a = (~0)<<(j+1);
        int b = (1<<i) - 1;
        int BitMask = a|b;
        return n & BitMask;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        System.out.print("Enter Value Of i and j : ");
        int i = s.nextInt();
        int j = s.nextInt();
        System.out.print("Cleared Range : " + ClearRange(n,i,j));
        s.close();
    }
}