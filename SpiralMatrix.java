import java.util.*;

public class SpiralMatrix{
    public static void PrintSpiralMatrix(int matrix[][]){
        int StartRow = 0;
        int StartCol = 0;
        int EndRow = matrix.length - 1;
        int EndCol = matrix[0].length - 1;

        while(StartRow <= EndRow && StartCol <= EndCol){
            //top
            for(int j=StartCol ; j<=EndCol ; j++){
                System.out.print(matrix[StartRow][j] + " ");
            }

            //right
            for(int i=StartRow+1 ; i<=EndRow ; i++){
                System.out.print(matrix[i][EndCol] + " ");
            }

            //bottom
            for(int j=EndCol-1 ; j>=StartCol ; j--){
                // if(StartRow == EndRow){
                //     break;
                // }
                System.out.print(matrix[EndRow][j] + " ");
            }

            //left
            for(int i=EndRow-1 ; i>=StartRow+1 ;i--){
                // if(StartCol == EndCol){
                //     break;
                // }
                System.out.print(matrix[i][StartCol] + " ");
            }

            StartCol++;
            StartRow++;
            EndRow--;
            EndCol--;
        }
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number of Row and Column : ");
        int n = s.nextInt();
        int m = s.nextInt();
        int matrix[][] = new int[n][m];
        for(int i=0 ; i<n ; i++){
            for(int j=0 ; j<m ; j++){
                matrix[i][j] = s.nextInt();
            }
        }
        PrintSpiralMatrix(matrix);
        s.close();
    }
}