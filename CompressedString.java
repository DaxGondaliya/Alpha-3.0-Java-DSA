import java.util.*;

public class CompressedString{
    public static String compressed(String str){
        StringBuilder NewStr = new StringBuilder("");
        for(int i=0 ; i<str.length() ; i++){ //O(n)
            //Integer to conver count in string we need object var
            Integer count = 1;
            //this cond is use for i<str.length()-1 to true this str.charAt(i+1)
            while(i<str.length()-1 && str.charAt(i) == str.charAt(i+1)){
                count++;
                i++;
            }
            NewStr.append(str.charAt(i));
            if(count > 1){
                NewStr.append(count.toString());
            }
        }
        return NewStr.toString();
    }
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter String : ");
        String str = s.next();
        System.out.print(compressed(str));
    }
}