import java.util.*;

public class LargestString{
    public static String Compare(String str[]){
        String largest = str[0];
        for(int i=0 ; i<str.length; i++){
            if(largest.compareTo(str[i]) < 0){
                largest = str[i];
            }
        }
        return largest;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number of Strings : ");
        int n = s.nextInt();
        System.out.print("Enter String Elements :");
        String str[] = new String[n];
        for(int i=0 ; i<n ; i++){
            str[i] = s.next();
        }
        System.out.print("Largest String is " + Compare(str));
        s.close();
    }
}