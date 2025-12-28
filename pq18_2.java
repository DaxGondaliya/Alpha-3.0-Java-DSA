import java.util.*;

public class pq18_2{
    public static int sum(int matrix[][]){
        int i=1 , sum=0;
        for(int j=0 ; j<matrix[0].length ; j++){
            sum += matrix[i][j];
        }
        return sum;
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
        System.out.print("The Sum of Second Row is " + sum(matrix));
    }
}