import java.util.*;

public class pq18_3{
    public static void PrintMatrix(int matrix[][]){
        for(int i=0 ; i<matrix.length ; i++){
            for(int j=0 ; j<matrix[0].length ; j++){
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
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
        System.out.println();
        System.out.println("Original Matrix : ");
        PrintMatrix(matrix);
        
        int transpos[][] = new int[m][n];
        for(int i=0 ; i<m ; i++){
            for(int j=0 ; j<n ; j++){
                transpos[i][j] = matrix[j][i];
            }
        }
        System.out.println();
        System.out.println("Transpos Matrix : ");
        PrintMatrix(transpos);
    }
}