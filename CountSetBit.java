import java.util.*;

public class CountSetBit{
    public static int CountSet(int n){
        int count = 0;
        while(n > 0){
            if((n & 1) != 0){ // check LSB
                count++;
            }
            n = n>>1;
        }
        return count;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number : ");
        int n = s.nextInt();
        System.out.print("Set Count is " + CountSet(n));
    }
}
