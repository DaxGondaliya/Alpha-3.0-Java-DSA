import java.util.*;

public class OnlinePra{
     public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        for(int i=1 ; i<=2*n-1 ; i++){
            for(int j=1 ; j<=2*n-1 ; j++){
                if(j - i == n-1 || i - j == n-1 || i + j == n+1 || i + j == 3*n - 1){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        s.close();
    }
}