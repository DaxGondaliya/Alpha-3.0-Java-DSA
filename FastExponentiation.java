import java.util.*;

public class FastExponentiation{
    public static int FastExpo(int n ,int p){
        int ans = 1;
        while(p>0){
            if((p & 1) != 0){
                ans = ans * n;
            }
            n = n * n;
            p= p>>1;
        }
        return ans;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number and Power : ");
        int n = s.nextInt();
        int p = s.nextInt();
        System.out.print(FastExpo(n,p));
    }
}