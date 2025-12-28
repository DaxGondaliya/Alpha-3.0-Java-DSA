import java.util.*;

public class FizzBuzz{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int num;
        System.out.print("Enter Number : ");
        num = s.nextInt();
        if((num%3)==0 && (num%5)==0){
            System.out.print("FizzBuzz");
        }
        else if((num%3) == 0){
            System.out.print("Fizz");
        }
        else if((num%5) == 0){
            System.out.print("Buzz");
        }
        else{
            System.out.print(num);  
        }
    }
}