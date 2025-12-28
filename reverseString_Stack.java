import java.util.*;

public class reverseString_Stack {
    public static StringBuilder reverseString(String str){
        StringBuilder ans = new StringBuilder("");
        Stack<Character> s = new Stack<>();

        for(int i=0 ; i<str.length() ; i++){
            s.push(str.charAt(i));
        }

        while(!s.isEmpty()){
            ans.append(s.pop());
        }
        return ans;
    }
    public static void main(String[] args) {
        String str = "ABC";
        System.out.println(reverseString(str));
    }
}
