
package Recursion.Backtracking;

public class NKnights2 {

    public static void main(String[] args) {
        int n = 4;
        boolean[][] board = new boolean[n][n];
        Knights(board, 0, 0, 4);
    }

    public static void Knights(boolean[][] board, int row, int col, int knights) {
        if (knights == 0) { // Base case: All knights have been placed successfully
            display(board);
            System.out.println();
            return;
        }
        if (row == board.length - 1 && col == board[0].length) {    // Base case: All cells have been checked
            return;
        }
        if (col == board[0].length) {   // If we reach the end of a row, move to the next row
            Knights(board, row + 1, 0, knights);
            return;
        }

        //Place a knight at the current position
        if (isSafe(board, row, col)) {
            board[row][col] = true;
            Knights(board, row, col + 1, knights - 1);  // Recursively place the remaining knights
            board[row][col] = false;    // Backtracking: Remove the knight
        }
        Knights(board, row, col + 1, knights);  //Skip the current cell
    }

    // Checks whether placing a knight at the given position is safe
    private static boolean isSafe(boolean[][] board, int row, int col) {
        if(isValid(board, row - 2, col - 1)){
            if(board[row - 2][col - 1]){
                return false;
            }
        }
        if(isValid(board, row - 2, col + 1)){
            if(board[row - 2][col + 1]){
                return false;
            }
        }
        if(isValid(board, row - 1, col - 2)){
            if(board[row - 1][col - 2]){
                return false;
            }
        }
        if(isValid(board, row -1, col + 2)){
            if(board[row - 1][col + 2]){
                return false;
            }
        }
        return true;
    }
    private static boolean isValid(boolean[][] board, int row, int col) {
        if(row >= 0 && row < board.length && col >= 0 && col < board.length){
            return true;
        }
        return false;
    }
    // Displays the chessboard
    public static void display(boolean[][] board) {

        for (boolean[] row : board) {

            for (boolean cell : row) {

                if (cell) {
                    System.out.print("K ");
                } else {
                    System.out.print("X ");
                }
            }

            System.out.println();
        }
    }
}
