import java.util.*;

public class Factorial{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int n;
        int fact = 1;
        System.out.print("Enter Number : ");
        n = s.nextInt();
        if(n == 0){
            System.out.print("0! = 1");
        }
        else{
            for(int i=n ; i>=1 ; i--){
                fact = fact*i;
            }
            System.out.print(n + "! = " + fact);
        }
    }
}