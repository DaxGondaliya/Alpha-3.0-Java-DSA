import java.util.*;

public class GridWays {
    public static int gridways(int i,int j,int n , int m){
        //base
        if(i==n-1 && j==m-1){
            return 1;
        }else if(i==n || j==n){
            return 0;
        }
        int w1 = gridways(i+1, j, n, m);
        int w2 = gridways(i, j+1, n, m);
        return w1+w2;
    }
    //another ways to solve it is permutation using formula
    //(n-1+m-1)!
    //----------- is Divide by
    //(n-1)!(m-1)!
    public static void main(String arg[]){
        Scanner s = new Scanner(System.in);
        System.out.print("Enter Rows and Column : ");
        int n = s.nextInt();
        int m = s.nextInt();
        System.out.print("There are " + gridways(0, 0, n, m) + " ways");
        s.close();
    }
}
