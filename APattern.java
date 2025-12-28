import java.util.*;

public class APattern{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n ; j++){
            if(i >= 4){
                if((i == n-1 && j == 1) || (i == n-1 && j == n) || (i == n && j == 1) || (i == n && j == n)){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
                if(i == n/2 + 1){
                    System.out.print("* ");
                }
            if(i < 3){
                if(j-i == 2 || j+i == 4){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            }
            System.out.println();
        }
        s.close();
    }
}