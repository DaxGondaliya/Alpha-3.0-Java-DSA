import java.util.*;

public class Triangle0_1{
    public static void Triangle(int row){
        for(int i=1 ; i<=row ; i++){
            for(int j =1 ; j<=i ; j++){
                if((i+j) % 2 == 0){
                    System.out.print(1 + " ");
                }
                else{
                    System.out.print(0 + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number Of Rows : ");
        int row = s.nextInt();
        Triangle(row);
    }
}