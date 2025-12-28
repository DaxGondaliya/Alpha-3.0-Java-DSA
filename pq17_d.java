import java.util.*;

public class pq17_d{
    public static void CountingSort(int arr[]){
        int largest = Integer.MIN_VALUE;  //find largest value among given array
        for(int i=0 ; i<arr.length ; i++){
            largest = Math.max(largest , arr[i]);
        }

        int count[] = new int[largest+1];
        for(int i=0 ; i<arr.length ; i++){ //counting number from original array
            count[arr[i]]++;
        }

        int j=0;
        for(int i=count.length-1 ; i>=0 ; i--){ //sorting
            while(count[i]>0){
                arr[j] = i;
                j++;
                count[i]--;
            }
        }
    }

    public static void PrintArray(int arr[]){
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
        CountingSort(arr);
        PrintArray(arr);
    }
}