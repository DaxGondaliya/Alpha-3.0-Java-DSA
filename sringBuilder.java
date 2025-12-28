public class sringBuilder {
    public static void main(String arg[]){
        StringBuilder sb = new StringBuilder("");
        for(char i='a' ; i<='z' ; i++){
            sb.append(i);
        }
        System.out.println(sb);
    }
}
