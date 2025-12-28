public class MergeSort{
    public static void PrintArray(int arr[]){
        for(int i=0 ; i<arr.length ; i++){
            System.out.print(arr[i] + " ");
        }
    }

    public static void merge(int arr[] , int start , int mid , int end){
        int temp[] = new int[end - start + 1];
        int i = start; //for left part
        int j = mid+1; // for right part
        int k = 0; // for temp index;

        while(i<=mid && j<=end){ 
            if(arr[i] < arr[j]){
                temp[k] = arr[i];
                i++;
            }
            else{
                temp[k] = arr[j];
                j++;
            }
            k++;
        }

        while (i <= mid) {   //left
            temp[k++] = arr[i++];
        }

        while(j <= end){    //right
            temp[k++] = arr[j++];
        }
bu
        //copy arr from temp
        for(k = 0 , i = start ; k<temp.length ; k++, i++){
            arr[i] = temp[k];
        }
    }

    public static void mergesort(int arr[] , int start , int end){
        if(start >= end){
            return;
        }
        int mid = (start + end)/2;
        mergesort(arr, start, mid); // for left side array
        mergesort(arr, mid+1, end); // for left side array
        merge(arr, start, mid, end);

    }

    public static void main(String arg[]){
        int arr[] = {5 , 2 , 4 , 3 , 1 , 0 };
        mergesort(arr, 0, arr.length-1);
        PrintArray(arr);
    }
}