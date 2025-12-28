import java.util.*;
import java.util.Arrays;
import java.util.Collections;

public class InbuiltSort{
    public static void printarray(Integer arr[]){
        for(int i=0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String arg[]){
        //int is premetive data type    
        Scanner s = new Scanner(System.in);
        System.out.print("Enter size of Array : ");
        int n = s.nextInt();
        Integer arr[] = new Integer[n];
        for(int i=0 ; i<n ; i++){
            arr[i] = s.nextInt();
        }
        //Arrays.sort(arr , 0 , 4); //
        Arrays.sort(arr , Collections.reverseOrder()); //reverseOrder fuction only work on obj that's why we use Integer 
        printarray(arr);
    }
}