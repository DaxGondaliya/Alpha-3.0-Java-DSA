import java.util.*;

public class pq17_b{
    public static void SelectionSort(int arr[]){
        for(int i=0 ; i<arr.length-1 ; i++){ //turn
            int SmallValue = i;
            for(int j=i+1 ; j<arr.length ; j++){
                if(arr[SmallValue] < arr[j]){
                    SmallValue = j;         //smallest value index change
                }
            }
            int temp = arr[SmallValue]; //swap
            arr[SmallValue] = arr[i];
            arr[i] = temp;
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
        SelectionSort(arr);
        PrintArray(arr);
    }
}