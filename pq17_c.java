import java.util.*;

public class pq17_c{
    public static void InsertionSort(int arr[]){
        for(int i=1 ; i<arr.length ; i++){ //turns
            int Current = arr[i];
            int Previous = i-1;
            while(Previous >= 0 && arr[Previous] < Current){
                arr[Previous+1] = arr[Previous];
                arr[Previous] = Current;
                Previous--;
            }
            //another trick
            //arr[Previous+1] = Current;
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
        InsertionSort(arr);
        PrintArray(arr);
    }
}