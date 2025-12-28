import java.util.*;

public class SquarePattern{
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int row ,column;
        System.out.print("Enter Number of row and column : ");
        row = s.nextInt();
        column = row;
        for(int i = 1 ; i <= row ; i++){
            for(int j = 1 ; j <= column ; j++){
                System.out.print("*  ");
            }
            System.out.print("\n");
        }
        s.close();
    }
}