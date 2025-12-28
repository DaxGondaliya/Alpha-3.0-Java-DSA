import java.util.*;

public class whileSum{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int n,i=1,sum=0;
        System.out.print("Enter Number : ");
        n = s.nextInt();
        while(i <= n){
            sum += i;
            System.out.print(i + " + ");
            i++; 
        }
        System.out.print("= " + sum);
    }
}