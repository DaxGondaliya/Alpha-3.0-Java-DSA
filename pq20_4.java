public class pq20_4{
    public static void main(String arg[]){
        for(char ch = 'A' ; ch <= 'Z' ; ch++){
            // here Role play by ASCII values
            // for A = 65 , a = 97 , ' ' = 32;
            //A   = 1000001 = 65
            //' ' = 0100000 = 32

            // A | ' ' = a;
            
            //a   = 1100001 = 97
            System.out.print((char)(ch | ' '));
        }
    }
}