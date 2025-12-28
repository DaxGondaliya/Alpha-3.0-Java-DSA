import java.util.*;

public class PassOrFail{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Your obtain Marks : ");
        int marks = s.nextInt();
        String result = (marks >= 33) ? "PASS" : "FAIL" ; 
        System.out.print(result);
    }
}