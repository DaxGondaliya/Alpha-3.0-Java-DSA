import java.util.*;

public class CountingSort{
    public static void countingsort(int arr[]){
        // for find largest
        int largest = Integer.MIN_VALUE;
        for(int i=0 ; i<arr.length ; i++){
            largest = Math.max(largest , arr[i]);
        }

        // for counting
        int count[] = new int[largest + 1];
        for(int i=0 ; i<arr.length ; i++){
            count[arr[i]]++;
        }

        //sorting
        int j=0;
        for(int i=0 ; i<count.length ; i++){
            while(count[i]>0){
                arr[j] = i;
                j++;
                count[i]--;
            }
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
        countingsort(arr);
        printarray(arr);
    }
}