public class RotatedArray {
    public static int Search(int arr[] , int target , int start , int end){
        if(start > end){
            return -1;
        }
        int mid = (start+end)/2;
        if(arr[mid] == target){
            return mid;
        }
        //mid on L1
        if(arr[start] < arr[mid]){
            //case a left
            if(arr[start] <= target && target <= arr[mid]){
                return Search(arr, target, start, mid-1);
            }
            //case b right
            else{
                return Search(arr, target, mid+1, end);
            }
        }

        //mid on L2
        else{
            //case c right
            if(arr[mid]<= target && target <= arr[end]){
                return Search(arr, target, mid+1, end);
            }
            else{
                return Search(arr, target, start, mid-1);
            }
        }
    }
    public static void main(String arg[]){
        int arr[] = {7 , 3 , 4 , 1 , 0 , 8 , 2};
        System.out.println(Search(arr, 1, 0, arr.length));
    }
}
