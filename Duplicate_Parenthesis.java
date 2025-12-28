import java.util.*;

public class Duplicate_Parenthesis {
    public static boolean isDuplicate(String str){
        Stack<Character> s = new Stack<>();
        for(int i=0 ; i<str.length() ; i++){
            //closing
            char ch = str.charAt(i);
            if(ch == ')'){
                int count = 0;
                while(s.pop() != '('){
                    count++;
                }
                if(count<1){
                    return true;
                }
            }else{
                s.push(ch);
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter String  : ");
        String str = s.next();
        System.out.println("Duplicate String : " + isDuplicate(str));
        s.close();
    }
}
