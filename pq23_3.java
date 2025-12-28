public class pq23_3 {
    public static void StringLength(String str,int i){
        int count = 0;
        if(str.charAt(i) == ' '){
            return count;
        }
        count++;
        StringLength(str, i+1);
        return 0;
    }

    public static void main(String arg[]){
        String str = "Daksh";
        System.out.println(StringLength(str, 0));
    }
}
