import java.util.*;

public class DPattern{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=n ; j++){
                if(i == 1 || i == n || j==1 || j ==n){
                    if((i == 1 && j == n) || (i == n && j == n)){
                        System.out.print("  ");
                    }
                    else{
                        System.out.print("* ");
                    }
                }
                else{
                        System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}