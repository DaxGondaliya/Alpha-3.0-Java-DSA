public class LinearSearch{
    
    public static int linearsearch(int number[] , int key){
        for(int i=0 ; i<number.length ; i++){
            if(number[i] == key){
                return i;
            }
        }
        return -1;
    }

    public static void main(String arg[]){
        int number[] = {1 , 5 , 7 , 15 , 45 , 12 , 44 , 11};
        int key = 45;
        int index = linearsearch(number , key);
        if(index == -1){
            System.out.print("NOT FOUND");
        }
        else{
            System.out.print("Key is at Index : " + index);
        }
    }
}