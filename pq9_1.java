import java.util.*;

public class pq9_1{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter number : ");
        int num = s.nextInt();
        String res = num>=0 ? "Positive" : "Negative" ;
        System.out.print(res);
    }
}