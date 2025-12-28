import java.util.*;

public class SubString{
    public static String SubString(String str , int start , int end){
        String substring = "";
        for(int i=start ; i<end ; i++){
            substring += str.charAt(i);
        }
        return substring;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter String : ");
        String str = s.next();
        System.out.print("Enter Starting and Ending Index : ");
        int start = s.nextInt();
        int end = s.nextInt();
        System.out.print("Sub String is " + SubString(str , start , end));

        //Inbuild Function
        //str.substring(start , end);
        //System.out.print(str.substring(0,5));
    }
}