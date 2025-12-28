public class Kadans{
    public static void kadans(int number[]){
        int Max= Integer.MIN_VALUE;
        int negativeMax = Integer.MIN_VALUE;
        int positive = 0;
        int Sum= 0; 

        //Kadan's
        for(int i=0 ; i<number.length ; i++){
            //for check number is positive or not
            if(number[i] > 0){
                positive = 1;
            }
            negativeMax = Math.max(negativeMax,number[i]);

            Sum = Sum + number[i];
            if(Sum < 0){
                Sum = 0;
            }
            Max = Math.max(Sum,Max);
        }
        if(positive == 1){
        System.out.print("Max Sum is " + Max);
        }
        else{
        System.out.print("Max Sum is " + negativeMax);
        }
    }
    
    public static void main(String arg[]){
        int number[] = {-8 , -4 , -5 , -3 , -2};
        kadans(number);
    }
}