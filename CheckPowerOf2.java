import java.util.*;

public class CheckPowerOf2{
    public static boolean isPowerOf2(int n){
        if(n==1){
            return false;
        }
        else if((n & (n-1)) == 0){
            return true;
        }
        return false;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number :");
        int n = s.nextInt();
        System.out.print(isPowerOf2(n));
        s.close();
    }
}