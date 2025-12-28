import java.util.*;

public class pq9_3{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int week;
        System.out.print("Enter Week number : ");
        week = s.nextInt();
        switch(week){
            case 1 : System.out.print("Monday");
            break;
            case 2 : System.out.print("Tuesday");
            break;
            case 3 : System.out.print("Wednesday");
            break;
            case 4 : System.out.print("Thursday");
            break;
            case 5 : System.out.print("Friday");
            break;
            case 6 : System.out.print("Saturday");
            break;
            case 7 : System.out.print("Sunday");
            break;
            default : System.out.print("Enter Valid Week Number");
            break;
        }
    } 
}