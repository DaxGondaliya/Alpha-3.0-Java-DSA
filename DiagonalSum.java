import java.util.*;

public class DiagonalSum{
    public static int diagonalsum(int matrix[][]){
        int sum = 0;
        // for(int i=0 ; i<matrix.length ; i++){         //time complexity O(n^2)
        //     for(int j=0 ; j<matrix[0].length ; j++){
        //         if(i == j){
        //             sum += matrix[i][j];
        //         }
        //         else if(i + j == matrix.length-1){
        //             sum += matrix[i][j];
        //         }
        //     }

        //secod approch for time complexity O(n)
            for(int i=0 ; i<matrix.length ; i++){
                //primary
                sum += matrix[i][i];
    
                //secondary
                if(i != matrix.length-1-i){
                    sum += matrix[i][matrix.length-1-i];
                }
    
            }
        return sum;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("enter size of row and Column : ");
        int n = s.nextInt();
        int m = s.nextInt();
        int matrix[][] = new int[n][m];
        if(n == m){
            for(int i=0 ; i<n ; i++){
                for(int j=0 ; j<m ; j++){
                    matrix[i][j] = s.nextInt();
                }
            }
            System.out.print(diagonalsum(matrix));
        }
        else{
            System.out.print("Enter Row and Column of Square Matrix.");
        }
    }
}