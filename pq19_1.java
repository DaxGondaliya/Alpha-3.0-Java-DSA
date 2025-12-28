import java.util.*;

public class pq19_1{
    public static int isVowel(String str){
        int count = 0;
        for(int i=0 ; i<str.length(); i++){
            char ch = str.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count++;
            }
        }
        return count;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter String : ");
        String str = s.nextLine();
        System.out.print("Lower Case Vowels are " + isVowel(str) + " Times.");
    }
}