import java.util.*;

public class pq9_5{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int year;
        System.out.print("Enter Year : ");
        year = s.nextInt();
        if((year%400) == 0){
            System.out.print(year + " is a Leap year.");
        }
        else if((year%100) == 0){
            System.out.print(year + " is not a Leap year.");
        }
        else if((year%4) == 0){
            System.out.print(year + " is a Leap year.");
        }
    }
}