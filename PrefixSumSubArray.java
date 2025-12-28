public class PrefixSumSubArray{
    public static void MaxSum(int number[]){
        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        int sum = 0;
        int prefix[] = new int[number.length];

        //for calculate prefix array
        prefix[0] = number[0];
        for(int i=1 ; i<prefix.length ; i++){                  
            prefix[i] = prefix[i-1] + number[i];
        }

        for(int i=0 ; i<number.length ; i++){
            int start = i; // for better understand of formula take start = i
            for(int j=i ; j<number.length ; j++){
                int end = j; // for better understand of formula take end = j
                //for calculate prefix sum
                sum = start==0 ? prefix[end] : prefix[end] - prefix[start-1]; 

                if(max < sum){
                    max = sum;
                }
                if(min > sum){
                    min = sum;
                }
            }
        }
        System.out.println("Max Sum = " + max);
        System.out.println("Min Sum = " + min);
    }

    public static void main(String arg[]){
        int number[] = {1 , -2 , 6 , -1 , 3};
        MaxSum(number);
    }
}