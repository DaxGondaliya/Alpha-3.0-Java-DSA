import java.util.*;

public class Inverted_ReflectedHalfPyramid{
    public static void InvertHalfPyramid(int n){
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n-i ; j++){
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
        System.out.print("Enter Number Of Rows : ");
        int n = s.nextInt();
        InvertHalfPyramid(n);
    }
}