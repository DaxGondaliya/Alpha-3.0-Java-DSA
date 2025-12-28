import java.util.*;

public class large3{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Three Numbers : ");
        int a = s.nextInt();
        int b = s.nextInt();
        int c = s.nextInt();
        if((a>=b) && (a>=c)){
            System.out.print("First is Largest.");
        }
        else if(b>=c){
            System.out.print("Second is Largest.");
        }
        else{
            System.out.print("Third is Largest.");
        }
    }
}