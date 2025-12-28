import java.util.*;

public class EvenOddSum{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int number;
        int EvenSum = 0;
        int OddSum = 0;
        for(int i = 0 ; i < 5 ; i++){
            System.out.print("Enter Number " + (i+1) + " : ");
            number = s.nextInt();
            if((number%2) == 0){
                EvenSum += number;
            }
            else{
                OddSum += number;
            }
        }
        System.out.println("Sum of Even Numbers are " + EvenSum);
        System.out.println("Sum of Odd Numbers are " + OddSum);
    }
}