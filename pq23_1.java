class pq23_1{
    public static void SearchIndex(int arr[],int index,int value){
        if(index == arr.length){
            return ;
        }
        if(arr[index] == value){
            System.out.print(index + " ");
        }
        SearchIndex(arr, index+1,value);
    }
    public static void main(String arg[]){
        int arr[] = {3, 2, 4, 5, 6, 2, 7, 2, 2};
        SearchIndex(arr, 0, 2);
    }
}