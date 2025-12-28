import java.util.*;

public class Two_D_Array{
    public static boolean Search(int Matrix[][] , int key){
        for(int i=0 ; i<Matrix.length ; i++){
            for(int j=0; j<Matrix[0].length ; j++){
                if(Matrix[i][j] == key){
                    System.out.println("Found At Cell (" + (i+1) + "," + (j+1) + ")");
                    return true;
                }
            }
        }
        System.out.println("Key Not Found");
        return false;
    }
    
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        int Matrix[][] = new int [3][3];
        int n = Matrix.length; //number of rows
        int m = Matrix[0].length; //number of column
        int key = 10;

        for(int i=0 ; i<n ; i++){
            for(int j=0; j<m ; j++){
                Matrix[i][j] = s.nextInt();
            }
        }

        for(int i=0 ; i<n ; i++){
            for(int j=0; j<m ; j++){
                System.out.print(Matrix[i][j] + " ");
            }
            System.out.println();
        }
        System.out.print(Search(Matrix,key));
    }
}