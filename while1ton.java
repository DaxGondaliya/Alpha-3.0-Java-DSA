import java.util.*;

public class while1ton{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        int i = 1;
        while( i <= n ){
            System.out.println(i);
            i++;
        }
    }
}