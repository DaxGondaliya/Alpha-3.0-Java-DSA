import java.util.*;
//based on matrix solution 
public class XPattern{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Any Odd Number : ");
        int n = s.nextInt();
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n ; j++){
                if(i == j || i+j == n+1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}