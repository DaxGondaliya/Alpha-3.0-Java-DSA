import java.util.*;

public class StairCaseSearch{
    public static boolean staircase(int matrix[][] , int key){
        // (1) Approch 1
        // int row = 0 , col = matrix[0].length-1;
        // while(row<matrix.length && col>=0){
        //     if(matrix[row][col] == key){
        //         System.out.print("Key Found at Index (" + (row+1) + "," + (col+1) + ")");
        //         return true;
        //     }
        //     else if(key > matrix[row][col]){   //Bottom 
        //         row++;
        //     }
        //     else{  //Left
        //         col--;
        //     }
        // }
        // System.out.print("Key Not Found !");
        // return false;

        //(2) Approch 2
        int row=matrix.length-1 , col=0;
        while(row>=0 && col<matrix[0].length){
            if(matrix[row][col] == key){
                System.out.print("Key Found at Index (" + (row+1) + "," + (col+1) + ")");
                return true;
            }
            else if(key > matrix[row][col]){ //Right
                col++;
            }
            else{   //Top
                row--;
            }
        }
        System.out.print("Key Not Found !");
        return false;
    }

    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Row and Column : ");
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
        staircase(matrix,key);
    }
}