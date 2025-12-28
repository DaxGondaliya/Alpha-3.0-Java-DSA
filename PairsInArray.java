public class PairsInArray{
    public static void main(String arg[]){
        int number[] = {1 , 2 , 3 , 4 , 5 , 6};
        for(int i=0 ; i<number.length ; i++){
            for(int j=i+1 ; j<number.length ; j++){
                System.out.print("(" + i + "," + j + ") ");
            }
            System.out.println();
        }
    }
}