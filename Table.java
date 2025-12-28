import java.util.*;

public class Table{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int n;
        System.out.print("Enter number : ");
        n = s.nextInt();
        for(int i=1 ; i<=10 ; i++){
            System.out.println(n + " X " + i + " = " + (n*i));
        }
    }
}