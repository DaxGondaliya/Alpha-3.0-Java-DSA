import java.util.*;

public class EvenOrOdd{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int num;
        System.out.print("Enter Number : ");
        num = s.nextInt();
        if((num%2)==0){
            System.out.print(num + " is Even Number.");
        }
        else{
            System.out.print(num + " is Odd Number.");
        }
    }
}