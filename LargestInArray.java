public class LargestInArray{
    public static void Largest(int number[]){
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i=0 ; i<number.length ; i++){
            if(largest < number[i]){
                largest = number[i];
            }
            if(smallest > number[i]){
                smallest = number[i];
            }
        }
        System.out.println("Largest Value is " + largest);
        System.out.println("Smallest Value is " + smallest);
    }

    public static void main(String arg[]){
        int number[] = {4 , 7 , 5 , 8 , 3 , 2 };
        Largest(number);
    }
}