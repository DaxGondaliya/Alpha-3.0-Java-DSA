import java.util.*;

public class SortingPractice {
    public static void selectionsort(int arr[]){
        for(int turn = 0; turn<arr.length-1 ; turn++){
            int minPos = turn;
            for(int i=turn+1 ; i<arr.length ; i++){
                if(arr[minPos] > arr[i]){
                    minPos = i;
                }
            }
            int temp = arr[minPos];
            arr[minPos] = arr[turn];
            arr[turn] = temp;
        }
    }
    public static void insertionsort(int arr[]){
        for(int i=1 ; i<arr.length ; i++){
            int curr = arr[i];
            int pre = i-1;
            while(pre>=0 && arr[pre]>curr){
                arr[pre+1] = arr[pre];
                pre--;
            }
            arr[pre+1] = curr;
        }
    }
    public static void bubblesort(int arr[]){
        for(int i=0 ; i<arr.length-1 ; i++){
            for(int j=0 ; j<arr.length-1-i ; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }
    public static void printarr(int arr[]){
        for(int i=0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int arr[] = new int[n];
        for(int i=0 ; i<n ; i++){
            arr[i] = s.nextInt();
        }
        // selectionsort(arr);
        bubblesort(arr);
        printarr(arr);
        s.close();
    }
}
