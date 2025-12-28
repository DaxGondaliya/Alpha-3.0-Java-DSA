import java.util.*;

public class BubbleSort{
    public static void bubblesort(int arr[]){
        int swap = 0;
        for(int turn=0 ; turn<arr.length-1 ; turn++){ // total 0 to 3 turns for n=5
            for(int j=0 ; j<arr.length-1-turn ; j++){ 
                if(arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap++;
                }
            }
        }
        System.out.print("Total Number of Swaps = " + swap);
        System.out.println();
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
        bubblesort(arr);
        printarray(arr);
        s.close();
    }
}