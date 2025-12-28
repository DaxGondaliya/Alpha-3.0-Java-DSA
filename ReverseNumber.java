import java.util.*;

public class ReverseNumber{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int number;
        System.out.print("Enter Number : ");
        number = s.nextInt();
        int a , b = 0;
        while(number > 0){
            a = number % 10;
            number /= 10;
            b = b*10 + a;
        }
        System.out.print("Reversed Number is " + b);
        s.close();
    }
}