import java.util.*;

public class IsEvenMethod{
    public static boolean isEven(int n){
        if((n%2) == 0){
            return true;
        }
        return false;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int num = s.nextInt();
        System.out.print(isEven(num));
        
    }
}