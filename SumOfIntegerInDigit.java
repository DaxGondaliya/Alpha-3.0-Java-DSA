import java.util.*;

public class SumOfIntegerInDigit{
    public static int SumOfInteger(int n){
        int integer , sum = 0;
        while(n > 0){
            integer = n % 10;
            sum += integer;
            n /= 10;
        }
        return sum;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        int result = SumOfInteger(n);
        System.out.print("Sum Of Integer In " + n + " : " + result);
    } 
}