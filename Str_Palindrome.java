import java.util.*;

public class Str_Palindrome{
    public static boolean isPalindrome(String str){
        int i=0 , j=str.length()-1;
        while(i<=j){
            if(str.charAt(i) != str.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;

        // for(int i=0 ; i<str.length()/2 ; i++){
        //     if(str.charAt(i) != str.charAt(str.length()-1-i)){
        //         return false;
        //     }
        // }
        // return true;
    }
    
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter String : ");
        String str = s.next();
        System.out.print(isPalindrome(str));
    }
}