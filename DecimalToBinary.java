import java.util.*;

public class DecimalToBinary{
    public static int DeciToBi(int n){
        int a , b = 0 , i=0;
        while(n > 0){
            a = n % 2;
            b = b + a*(int)Math.pow(10,i);
            i++;
            n = n / 2;
        }
        return b;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int n , result;
        System.out.print("Enter Number : ");
        n = s.nextInt();
        result = DeciToBi(n);
        System.out.print("Binary of Decimal " + n + " is " + result);
    }
}