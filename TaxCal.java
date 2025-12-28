import java.util.*;

public class TaxCal{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int income;
        System.out.print("Enter your Income : ");
        income = s.nextInt();
        if(income < 500000){
            System.out.print("No need to pay Tax.");
        }
        else if(income >= 500000 && income < 1000000){
            System.out.print("You need to pay " + (income*0.2) + " Tax on your Income.");
        }
        else{
            System.out.print("You need to pay " + (income*0.3) + " Tax on your Income.");
        }
    }
}