import java.util.*;

public class Prime{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int num;
        int flag = 0;
        System.out.print("Enter Number : ");
        num = s.nextInt();
        for(int i=2 ; i<=Math.sqrt(num) ; i++){ 
        //for time complexity use sqrt(num) instead num/2.
            if((num%i) == 0){
                flag = 1;
                break;
            }
        }
        if(flag == 0){
            System.out.print(num + " is a Prime Number.");
        }
        else{
            System.out.print(num + " is not a Prime Number.");
        }
    }
}