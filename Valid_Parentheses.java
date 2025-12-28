import java.util.*;

public class Valid_Parentheses {
    public static boolean isValid(String str){
        Stack<Character> s = new Stack<>();

        for(int i=0 ; i<str.length() ; i++){
            char ch = str.charAt(i);
            //opening
            if(ch == '(' || ch == '{' || ch == '['){
                s.push(ch);
            }else{
                //closing
                if(s.isEmpty()){
                    return false;
                }
                if(s.peek() == '(' && str.charAt(i) == ')'
                    || s.peek() == '{' && str.charAt(i) == '}'
                    || s.peek() == '[' && str.charAt(i) == ']'
                ){
                    s.pop();
                }else{
                    return false;
                }
            }
        }
        if(!s.isEmpty()){
            return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter String : ");
        String str = s.next();
        System.out.print("Valid Paranthesis : " + isValid(str));
        s.close();
    }
}
