import java.util.*;

//another way first convert whole string into lowercase than use array.sort and sort string after check if same then true

public class pq19_4{
    public static boolean isAnagram(String str1 , String str2){
        if(str1.length() == str2.length()){
            for(int i=0 ; i<str1.length() ; i++){
                int count = 0;
                char ch = str1.charAt(i);
                for(int j=0 ; j<str2.length() ; j++){
                    if(ch == str2.charAt(j)){
                        count = 1;
                    }
                }
                if(count!=1){
                    return false;
                }
            }
        }
        else{
            return false;
        }
        return true;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter First String : ");
        String str1 = s.next();
        System.out.print("Enter Second String : ");
        String str2 = s.next();
        System.out.print("Str1 and Str2 is Anagram : " + isAnagram(str1 , str2));
    }
}