import java.util.Scanner;

public class SudokuSolver {
    static int check=0;
    public void solveSudoku(char[][] board) {
        check=0;
//        char[][] board2=new char[9][9];
        helper(board,0,0);
//        for(int i=0;i<9;i++){
//            for(int j=0;j<9;j++){
//                board[i][j]=board2[i][j];
//            }
//        }

    }

    private void helper(char[][] board, int row, int col) {
        if(row==9){
            check=1;
//            for(int i=0;i<9;i++){
//                for(int j=0;j<9;j++){
//                    board2[i][j]=board[i][j];
//                }
//            }
            return;
        }
        else if(board[row][col]!='.'){
            if(col!=8)helper(board,row,col+1);
            else helper(board,row+1,0);
        }
        else{
            for(char ch='1';ch<='9';ch++){
                if(isSafe(board,row,col,ch)){
                    board[row][col]=ch;
                    if(col!=8)helper(board,row,col+1);
                    else helper(board,row+1,0);
                    if(check==1) return;
                    board[row][col]='.';
                }
            }
        }
    }

    /*private boolean isValid(char[][] board, int row, int col, char ch) {
        for(int i=0;i< 9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.') continue;
                char num=board[i][j];
                board[i][j]='.';
                if(!isSafe(board,i,j,num)) return false;
                board[i][j]=num;
            }
        }
        return true;
    }*/
    public boolean isSafe(char[][] board,int row,int col,char num){
//        Check row
        for(int j=0;j<9;j++){
            if(board[row][j]==num) return false;
        }
//        check column
        for(int i=0;i<9;i++){
            if(board[i][col]==num) return false;
        }
//        Check smaller 3*3 matrix
        int sRow=row/3*3;
        int sCol=col/3*3;
        for(int i=sRow;i<sRow+3;i++){
            for(int j=sCol;j<sCol+3;j++){
                if(board[i][j]==num) return false;
            }
        }
        return true;

    }


    public static void main(String[] args) {
        SudokuSolver solver=new SudokuSolver();
        char[][] board=new char[9][9];
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Sudoku puzzle (use . for empty cells):");
        for(int i=0;i<9;i++){
            String line=sc.nextLine().replaceAll(" ","");
            for(int j=0;j<9;j++){
                board[i][j]=line.charAt(j);
            }
        }
        printBoard(board);
        solver.solveSudoku(board);
        System.out.println("\nSolved Sudoku: ");
        printBoard(board);
    }

    private static void printBoard(char[][] board) {
        for (int i = 0; i < 9; i++) {
            if (i % 3 == 0 && i != 0) {
                System.out.println("------+-------+------");
            }
            for (int j = 0; j < 9; j++) {
                if (j % 3 == 0 && j != 0) System.out.print("| ");
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}
