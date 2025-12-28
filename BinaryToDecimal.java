import java.util.*;

public class BinaryToDecimal{

    public static int BiToDeci(int n){
        int a,b=0,i=0;
        while(n>0){
        a = n % 10;
        b = (int)(b + a*Math.pow(2,i));
        i++;
        n = n / 10;
        }
        return b;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int n , result;
        System.out.print("Enter Binary Number : ");
        n = s.nextInt();
        result = BiToDeci(n);
        System.out.print("Decimal of Binary Number " + n + " is " + result);
        s.close();
    }
}