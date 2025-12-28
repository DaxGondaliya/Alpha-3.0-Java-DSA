import java.util.*;

public class LargestSmallestTwo_D{

    public static int Largest(int matrix[][]){
        int max = Integer.MIN_VALUE;
        for(int i=0 ; i<matrix.length ; i++){
            for(int j=0 ; j<matrix[0].length ; j++){
                max = Math.max(max , matrix[i][j]);
            }
        }
        for(int i=0 ; i<matrix.length ; i++){
            for(int j=0 ; j<matrix[0].length ; j++){
                if(matrix[i][j] == max){
                    System.out.println("Max at Index (" + (i+1) + "," +(j+1) + ")");
                }
            }
        }
        return max;
    }

    public static int Smallest(int matrix[][]){
        int min = Integer.MAX_VALUE;
        for(int i=0 ; i<matrix.length ; i++){
            for(int j=0 ; j<matrix[0].length ; j++){
                min = Math.min(min , matrix[i][j]);
            }
        }
        for(int i=0 ; i<matrix.length ; i++){
            for(int j=0 ; j<matrix[0].length ; j++){
                if(matrix[i][j] == min){
                    System.out.println("Min at Index (" + (i+1) + "," +(j+1) + ")");
                }
            }
        }
        return min;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number of Rows and Column : ");
        int n = s.nextInt();
        int m = s.nextInt();
        int matrix[][] = new int[n][m];
        for(int i=0 ; i<n ;i++){
            for(int j=0 ; j<m ; j++){
                matrix[i][j] = s.nextInt();
            }
        }
        System.out.println("Largest Value From Matrix is " + Largest(matrix));
        System.out.println("Smallest Value From Matrix is " + Smallest(matrix));
        s.close();
    }
}