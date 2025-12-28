import java.util.*;

public class SelectionSort{
    public static void selectionsort(int arr[]){
        for(int i=0 ; i<arr.length-1 ; i++){ //loop for count turns
        int minPos = i; //assume min element at i index
            for(int j=i+1 ; j<arr.length ; j++){
                if(arr[minPos] > arr[j]){
                    minPos = j;  //first change position than after swap values
                }
            }
            //swap
            int temp = arr[minPos];
            arr[minPos] = arr[i];
            arr[i] = temp;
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
        selectionsort(arr);
        printarray(arr);
        s.close();
    }
}