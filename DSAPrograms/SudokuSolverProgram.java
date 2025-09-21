package DSAPrograms;

import java.util.Scanner;

public class SudokuSolverProgram {

    public static boolean isSafe(char[][] board,int row,int col,int number){
        //row and column
        for(int i=0;i<board.length;i++){
            if (board[i][col] == (char)(number + '0')) {
                return false;
            }
            if (board[row][i] == (char)(number + '0')) {
                return false;
            }
        }

        //grid
        int startRow = (row/3) * 3;
        int startCol = (col/3) * 3;
        for(int i=startRow; i<startRow+3; i++){
            for(int j=startCol; j<startCol+3; j++){
                if (board[i][j] == (char)(number+'0')) {
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean helper(char[][] board, int row,int col){

        if (row == board.length) {
            return true;
        }
       int newrow = 0;
       int newcol = 0;
       if (col != board.length) {
        newrow = row;
        newcol = col+1;
       }
       else{
        newrow = row+1;
        newcol = 0;
       }
       if (board[row][col] != '.') {
        if (helper(board, newrow, newcol)) {
            return true;
        }
        else{
            for(int i=0;i<9;i++){
                if (isSafe(board,row,col,i)) {
                    board[row][col] = (char)(i+'0');
                    if (helper(board, newrow, newcol)) {
                        return true;
                    }
                    else{
                        board[row][col] = '.';
                    }
                }
            }
        }
       }
       return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number of row");
        char row = sc.next().charAt(0);
        System.out.println("Enetr the number of column");
        char col = sc.next().charAt(0);
        char board[][] = new char[row][col];
        helper(board, 0, 0);

    }
}
