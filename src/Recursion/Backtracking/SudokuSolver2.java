package Recursion.Backtracking;

import java.util.Arrays;

public class SudokuSolver2 {
    public static void main(String[] args){
        char[][] board = {
                {'5','3','.','.','7','.','.','.','.'},
                {'6','.','.','1','9','5','.','.','.'},
                {'.','9','8','.','.','.','.','6','.'},
                {'8','.','.','.','6','.','.','.','3'},
                {'4','.','.','8','.','3','.','.','1'},
                {'7','.','.','.','2','.','.','.','6'},
                {'.','6','.','.','.','.','2','8','.'},
                {'.','.','.','4','1','9','.','.','5'},
                {'.','.','.','.','8','.','.','7','9'}
        };
        solve(board);
//        for (int i = 0; i < board.length; i++) {
//            System.out.println(Arrays.toString(board[i]));
//        }
        printBoard(board);
    }
    public static boolean solve(char[][] board){
        for(int row = 0; row < board.length; row++){
            for (int col = 0; col < board[0].length; col++) {
                if(board[row][col] == '.'){
                    for(char ch = '1'; ch <= '9'; ch++){
                        if(isSafe(board, row, col, ch)){
                            board[row][col] = ch;
                            if(solve(board)){
                                return true;
                            } else {
                                board[row][col] = '.';
                            }
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }
    public static boolean isSafe(char[][] board, int row, int col, char ch){
        for(int i = 0; i < 9; i++){
            // Check the column
            if(board[i][col] == ch){
                return false;
            }
            // Check the row
            if(board[row][i] == ch){
                return false;
            }
            // Check 3x3 box
            if (board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == ch) {
                return false;
            }
        }
        return true;
    }
    public static void printBoard(char[][] board) {
        for (int row = 0; row < 9; row++) {
            if (row % 3 == 0 && row != 0) {
                System.out.println("-----------------------");
            }
            for (int col = 0; col < 9; col++) {
                if (col % 3 == 0 && col != 0) {
                    System.out.print("| ");
                }
                System.out.print(board[row][col] + " ");
            }
            System.out.println();
        }
    }
}
