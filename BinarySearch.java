public class BinarySearch{
    public static int binarysearch(int number[] , int key){
        int start = 0 ; int end = number.length - 1; // index
        while(start <= end){
            int mid = (start + end)/2;
            if(number[mid] == key){//found
                return mid;
            }
            if(number[mid] > key){ //1st half(left side)
                end = mid - 1;
            }
            else{         // 2nd hlaf(right side)
                start = mid + 1;
            }
        }
        return -1;
    }

    public static void main(String arg[]){
        int number[] = {2 , 4 , 6 , 8 , 10 , 12 , 14};
        int key = 12;
        System.out.print("Key is at Index : " + binarysearch(number , key));
    }
}