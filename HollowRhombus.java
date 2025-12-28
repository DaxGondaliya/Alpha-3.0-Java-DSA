import java.util.*;

public class HollowRhombus{
    public static void Rhombus(int row){
        for(int i=1 ; i<=row ; i++){
            for(int j=1 ; j<=row-i ; j++){
                System.out.print("  ");
            }
            for(int j=1 ; j<=row ; j++){
                if(i == 1 || i == row || j == 1 || j == row){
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
        System.out.print("Enter Number Of Rows : ");
        int row = s.nextInt();
        Rhombus(row);
    }
}