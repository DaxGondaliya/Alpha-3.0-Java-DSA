import java.util.*;

public class GmtToIst{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int year;
        int feb;
        int month;
        int day;
        int hour;
        int minute;
        System.out.print("Enter Year : ");
        year = s.nextInt();
        System.out.print("Enter Month (in Number) : ");
        month = s.nextInt();
        System.out.print("Enter Day : ");
        day = s.nextInt();
        System.out.print("Enter Hours : ");
        hour = s.nextInt();
        System.out.print("Enter Minute : ");
        minute = s.nextInt();


        hour += 5;
        minute += 30;

        if(minute >= 60){
            hour++;
            minute -= 60;
        }
        if(hour >=24){
            day++;
            hour -= 24;
        }
        if(month == 2){
            System.out.print("If Febuary is Leap year enter 1 else enter 0 : ");
            feb = s.nextInt();
            if(feb == 1){
                if(day >29){
                month++;
                day -= 29;
            }
            }
            else{
                if(day >28){
                month++;
                day -= 28;
            }
        }
        }
        if(month == 1 || month == 3 || month == 5 || month == 7 || month ==  8 || month == 10 || month == 12){
            if(day>31){
                month++;
                day -= 31;
            }
        }
        if(month ==  4 || month == 6 || month == 9 || month == 11){
            if(day>30){
                month++;
                day -= 30;
            }
        }
        if(month>12){
            year++;
            month -= 12;
        }
        System.out.print("Year : " + year + ", Month : " + month + ", Day : " + day + ", Hour : " + hour + ", Minute : " + minute);
    }
}