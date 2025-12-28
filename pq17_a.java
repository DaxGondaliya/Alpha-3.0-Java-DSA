import java.util.*;

public class pq17_a{
    public static void BubbleSort(int arr[]){
        for(int i=0 ; i<arr.length-1 ; i++){ //turn
            for(int j=0 ; j<arr.length-1-i ; j++){ 
                if(arr[j] < arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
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
        BubbleSort(arr);
        PrintArray(arr);
    }
}