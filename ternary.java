import java.util.*;

public class ternary{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int num = s.nextInt();
        String result = ((num%2) == 0) ? "Even" : "Odd";
        System.out.print(num + " is " + result + " Number.");
    }
}