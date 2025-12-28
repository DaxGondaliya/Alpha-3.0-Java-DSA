public class Sudoku_Solver {
    public static boolean isSafe(int sudoku[][] , int row , int col , int digit){
        //column
        for(int i=0 ; i<9 ; i++){
            if(sudoku[i][col] == digit){
                return false;
            }
        }

        //row
        for(int i=0 ; i<9 ; i++){
            if(sudoku[row][i] == digit){
                return false;
            }
        }

        //Grid
        int sr = (row/3)*3; //Starting row of grid
        int sc = (col/3)*3; //Starting colmun of grid
        // 3 X 3
        for(int i=sr ; i<sr+3 ; i++){
            for(int j=sc ; j<sc+3 ; j++){
                if(sudoku[i][j] == digit){
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean sudokusolver(int sudoku[][] , int row , int col){
        //base
        if(row == 9 && col == 0){
            return true;
        }

        //recursion
        int nextRow = row , nextCol = col+1;
        if(col+1==9){
            nextRow = row+1;
            nextCol = 0;
        }

        if(sudoku[row][col]!=0){
            return sudokusolver(sudoku, nextRow, nextCol);
        }

        for(int digit=1 ; digit<=9 ; digit++){
            if(isSafe(sudoku,row,col,digit)){
                sudoku[row][col] = digit;
                if(sudokusolver(sudoku, nextRow, nextCol)){
                    return true;
                }
                sudoku[row][col] = 0;
            }
        }

        return false;
    }

    public static void printSudoku(int sudoku[][]){
        for(int i=0 ; i<9 ; i++){
            for(int j=0 ; j<9 ; j++){
                System.out.print(sudoku[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(String arg[]){
        int sudoku[][] = {{0,1,4,2,0,0,9,3,8},
        {0,3,7,9,0,0,0,0,0},
        {8,0,9,0,1,0,5,7,0},
        {2,9,1,7,0,6,0,0,5},
        {7,5,6,0,0,0,0,1,9},
        {3,4,8,0,5,9,7,6,2},
        {9,8,5,0,0,0,2,0,0},
        {0,0,0,0,9,0,0,0,6},
        {0,6,0,0,4,0,8,9,0}};
        
        if(sudokusolver(sudoku,0,0)){
            System.out.println("Solution Exist");
            printSudoku(sudoku);
        }else{
            System.out.println("Solution Does't Exist");
        }
    }    
}