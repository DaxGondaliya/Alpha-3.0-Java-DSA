public class SubArrayMaxSumBruteForce{
    public static void main(String arg[]){
        int number[] = {1 , -2 , 6 , -1 , 3};
        int largest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE;
        for(int i=0 ; i<number.length ; i++){
            for(int j=i ; j<number.length ; j++){
                int sum=0;
                for(int k=i ; k<=j ; k++){
                    if(k == i){
                        System.out.print("{" + number[k]);
                        sum += number[k];
                    }
                    else{
                        System.out.print("," + number[k]);
                        sum += number[k];
                    }
                    if(k == j){
                        System.out.print("} Sum = ");
                    }
                }
                System.out.println(sum);
                if(largest < sum){
                    largest = sum;
                }
                if(smallest > sum){
                    smallest = sum;
                }
            }
            System.out.println();
        }
        System.out.println("Largest Sum is " + largest); 
        System.out.println("Smallest Sum is " + smallest); 
    }
}