public class QuickSort {
    public static void PrintArray(int arr[]){
        for(int i=0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void quickSort(int arr[] , int start , int end){
        if(start >= end){
            return;
        }
        //last element
        int pidx = Partition(arr,start,end);
        quickSort(arr, start, pidx-1);
        quickSort(arr, pidx+1, end);
    }

    public static int Partition(int arr[] , int start , int end){  
        int pivot = arr[end];
        int i = start - 1; //for make space for elements smaller than pivot

        for(int j=start ; j<end ; j++){
            if(arr[j] <= pivot){
                i++;
                int temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;
            }
        }
        i++;
            int temp = pivot;
            arr[end] = arr[i]; // here we cannot use pivot var to store arr[i] because we made to change in original array
            arr[i] = temp;
            return i;
    }
    public static void main(String arg[]){
        int arr[] = {5 , 3 , 6 , 1 , 0 , 7};
        quickSort(arr, 0, arr.length-1);
        PrintArray(arr);
    }
}
