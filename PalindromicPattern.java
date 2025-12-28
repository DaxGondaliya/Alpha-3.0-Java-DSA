import java.util.*;

public class PalindromicPattern{
    public static void Palindromic(int n){
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n-i ; j++){
                System.out.print("  ");
            }
            for(int j=i ; j>=1 ; j--){
                System.out.print(j + " ");
            }
            for(int j=2 ; j<=i ; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        Palindromic(n);
    }
}