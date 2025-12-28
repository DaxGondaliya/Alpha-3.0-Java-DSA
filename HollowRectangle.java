import java.util.*;

public class HollowRectangle{
    public static void HollowRec(int row , int column){
        for(int i = 1 ; i <= row ; i++){
            for(int j = 1 ; j <= column ; j++ ){
                if(i == 1 || i == row || j == 1 || j == column){
                    System.out.print("* ");
                }
                else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number of Rows : ");
        int row = s.nextInt();
        System.out.print("Enter Number of Columns : ");
        int column = s.nextInt();
        HollowRec(row , column);
        s.close();
    }
}