import java.util.*;

public class BinomialCoefficient{
    public static int factorial(int n){
        int fac = 1;
        for(int i=1 ; i<=n ; i++){
            fac = fac * i ;
        }
        return fac;
    }


    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int n , r;
        int coefficient;
        System.out.print("Enter value of n : ");
        n = s.nextInt();
        System.out.print("Enter value of r : ");
        r = s.nextInt();
        coefficient = factorial(n)/(factorial(r)*factorial(n-r));
        System.out.print("Bionomial Coefficient : " + coefficient);
        s.close();
    }
}