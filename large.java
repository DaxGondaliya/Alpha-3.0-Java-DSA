import java.util.*;

public class large{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int a,b;
        System.out.print("Enter First Number : ");
        a = s.nextInt();
        System.out.print("Enter Second Number : ");
        b = s.nextInt();
        if(a>b){
            System.out.print(a + " is Larger than " + b + ".");
        }
        else if(a==b){
            System.out.print(a + " and " + b + " Both are Equal.");
        }
        else{
            System.out.print(b + " is Larger than " + a + ".");
        }
    }
}