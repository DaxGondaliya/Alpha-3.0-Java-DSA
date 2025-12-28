import java.util.*;

public class InsertionSort{
    static int count = 0;
    public static void insertionsort(int arr[]){
        for(int i=1 ; i<arr.length ; i++){ //turns
            int curr = arr[i]; //here we create temp var bcs when big element push to right side curr var value change
            int prev = i-1;
            // find right position
            while(prev >= 0 && arr[prev] > curr){
                arr[prev+1] = arr[prev];
                prev--;
                count++;
            }
            //insertion 
            arr[prev+1] = curr;
        }
    }

    public static void printarray(int arr[]){
        for(int i=0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter size of Array : ");
        int n = s.nextInt();
        int arr[] = new int[n];
        for(int i=0 ; i<n ; i++){
            arr[i] = s.nextInt();
        }
        insertionsort(arr);
        printarray(arr);
        System.out.println(count);
        s.close();
    }
}