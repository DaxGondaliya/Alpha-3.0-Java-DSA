import java.util.*;

public class WeekdayOrWeekend{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int day;
        System.out.print("Enter Day : ");
        day = s.nextInt();
        switch(day){
            case 1,2,3,4,5 : {
                System.out.print("Weekday");
                break;
            }
            case 6,7 : {
                System.out.print("Weekend");
                break;
            }
            default : {
                System.out.print("Invalid Day");
                break;
            }
        }
    }
}