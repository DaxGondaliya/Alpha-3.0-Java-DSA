import java.util.*;

public class ConvertToUpper{
    public static String toUpper(String str){
        StringBuilder sb = new StringBuilder("");
        char ch = Character.toUpperCase(str.charAt(0));
        sb.append(ch);
        for(int i=1 ; i<str.length() ; i++){ //O(n)
            if(str.charAt(i) == ' ' && i<str.length()-1){
                // i<str.length()-1 condition use for check after space character is available or not

                /* i<str.length()-1 this is a index of last character 
                so i is must less than last character index bcs after 
                it ensure that after space character is available.
                we increase i for convert next charater to upper case*/

                sb.append(str.charAt(i));
                i++;
                sb.append(Character.toUpperCase(str.charAt(i)));
            }
            else{
                sb.append(str.charAt(i));
            }
        }
        return sb.toString();
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter String : ");
        String str = s.nextLine();
        System.out.print(toUpper(str));
    }
}