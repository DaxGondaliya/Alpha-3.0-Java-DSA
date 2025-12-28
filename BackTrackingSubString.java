public class BackTrackingSubString {
    public static void SubString(String str,int i,String ans){
        //base case
        if(i == str.length()){
            System.out.println(ans);
            return;
        }
        //Work
        //No
        SubString(str,i+1,ans);
        //Yes
        SubString(str, i+1, ans+str.charAt(i));
    }
    public static void main(String arg[]){
        String str = "abc";
        SubString(str, 0, "");
    }
}
