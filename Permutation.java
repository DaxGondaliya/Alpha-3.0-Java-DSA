import java.util.*;

public class Permutation {
    public static void FindPermutation(String str , String ans){
        //base case
        if(str.length()==0){
            System.out.println(ans);
            return;
        }
        //Time Complexity = O(n*n!)
        //Work
        for(int i=0 ; i<str.length() ; i++){
            char curr = str.charAt(i);
            String Newstr = str.substring(0, i) + str.substring(i+1);
            FindPermutation(Newstr, ans+curr);
        }
    }
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter String : ");
        String str = s.nextLine();
        FindPermutation(str, "");
        s.close();
    }
}