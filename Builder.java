public class Builder{
    public static void main(String arg[]){
        StringBuilder sb = new StringBuilder("");
        for(char i='a' ; i<='z' ; i++){
            sb.append(i);
        }
        //O(26)
        //if we use String instead of StringBuilder O(n^2)
        System.out.print(sb);
    }
}