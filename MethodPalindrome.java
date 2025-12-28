import java.util.*;

public class MethodPalindrome{
    public static boolean isPalindome(int n){
        int num = n;
        int a , b = 0;
        while(n>0){
            a = n % 10 ; 
            b = b*10 + a;
            n = n / 10;
        } 
        if(num == b){
            return true;
        }
        return false;
    }
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int number;
        System.out.print("Enter Number : ");
        number = s.nextInt();
        if(isPalindome(number)){
            System.out.print(number + " is a Palindrome Number.");
        }
        else{
            System.out.print(number + " is not a Palindrome Number.");
        }
        s.close();
    }
}