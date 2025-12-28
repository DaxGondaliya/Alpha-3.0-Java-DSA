public class pq23_2 {
    public static void toString(int n){
        String digit[] = {"zero" , "one" , "two" , "three" , "four" , "five" , "six" , "seven" , "eight" , "nine"};

        if(n == 0){
            return ;
        }
        int last = n % 10;
        n = n / 10;
        toString(n);
        System.out.print(digit[last] + " "); 
    }

    public static void main(String arg[]){
        toString(1234);
    }
}
