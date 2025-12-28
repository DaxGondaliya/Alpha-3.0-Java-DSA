import java.util.*;

public class pq18_1{
    public static int Searching(int matrix[][] , int key){
        //Doubt
        // int row = 0 , col = matrix[0].length-1;
        // while(row<matrix.length && col>=0){
        //     if(matrix[row][col] == key){
        //         count++;
        //     }
        //     else if(key < matrix[row][col]){ //Left
        //         col--;
        //     }
        //     else{ //Bottom
        //         row++;
        //     }
        // }
        int count = 0;

        for(int i=0 ; i<matrix.length ; i++){
            for(int j=0 ; j<matrix[0].length ; j++){
                if(matrix[i][j] == key){
                    count++;
                }
            }
        }
        return count;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Number of Row and Column : ");
        int n = s.nextInt();
        int m = s.nextInt();
        System.out.print("Enter Key : ");
        int key = s.nextInt();
        int matrix[][] = new int[n][m];
        for(int i=0 ; i<n ; i++){
            for(int j=0 ; j<m ; j++){
                matrix[i][j] = s.nextInt();
            }
        }
        System.out.print(key + " is " + Searching(matrix,key) + " Times in Given Matrix.");
    }
}