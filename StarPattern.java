import java.util.*;

public class StarPattern{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int n;
        System.out.print("Enter Number : ");
        n = s.nextInt();
        for(int i=1 ; i<=n ; i++){
            for(int j=1 ; j<=i ; j++){
                System.out.print("*  ");
            }
            System.out.print("\n");
        }
    }
}