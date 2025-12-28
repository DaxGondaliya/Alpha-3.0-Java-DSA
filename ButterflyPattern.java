import java.util.*;

public class ButterflyPattern{
    public static void Butterfly(int n){
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=i ; j++){
                System.out.print("* ");
            }
            for(int j=1 ; j<=2*(n-i) ; j++){
                System.out.print("  ");
            }
            for(int j=1 ; j<=i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i=n ; i>=1 ; i--){
            for(int j=1 ; j<=i ; j++){
                System.out.print("* ");
            }
            for(int j=1 ; j<=2*(n-i) ; j++){
                System.out.print("  ");
            }
            for(int j=1 ; j<=i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        Butterfly(n);
        s.close();
    }
}