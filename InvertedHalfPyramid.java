import java.util.*;

public class InvertedHalfPyramid{
    public static void InvertedHalfPyramid(int n){
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n+1-i ; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        InvertedHalfPyramid(n); 
    }
}