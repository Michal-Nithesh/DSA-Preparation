
package Recursion.Backtracking;

public class NQueens {

    public static void main(String[] args) {
        int n = 4;

        // Create a 4x4 chessboard, False means the cell is empty, True means a queen is placed in that cell.
        boolean board[][] = new boolean[n][n];

        // Start placing queens from row 0, The method returns the total number of valid arrangements.
        System.out.println(queens(board, 0));
    }

    public static int queens(boolean[][] board, int row) {

        // BASE CONDITION:
        // If row == board.length, it means we have successfully, placed queens in all rows. So, we found one valid arrangement.
        if(row == board.length) {
            // Print the current chessboard arrangement.
            display(board);
            System.out.println();
            // Return 1 because we found one valid solution.
            return 1;
        }

        // Stores the total number of valid arrangements, found from the current row onwards.
        int count = 0;

        // Try placing a queen in every column of the current row.
        for(int col = 0; col < board.length; col++) {

            // Check whether placing a queen at (row, col)
            // is safe or not.
            if(isSafe(board, row, col)) {

                // CHOOSE:
                // Place the queen at the current position.
                board[row][col] = true;

                // EXPLORE:
                // Move to the next row and recursively
                // try placing the remaining queens.
                count += queens(board, row + 1);

                // UNDO (BACKTRACKING):
                // Remove the queen after exploring this path.
                // This allows us to try another column
                // in the current row.
                board[row][col] = false;
            }
        }

        // Return the total number of valid solutions.
        return count;
    }

    private static boolean isSafe(boolean[][] board, int row, int col) {

        // CHECK COLUMN:
        // Check whether any queen already exists in this column.
        // We only need to check previous rows because
        // queens are placed from top to bottom.
        for(int i = 0; i < board.length; i++) {
            if(board[i][col]) {
                return false;
            }
        }

        // CHECK LEFT DIAGONAL:
        // Move diagonally upwards and left.
        // Math.min(row, col) gives the maximum
        // number of steps possible in this direction.
        int maxLeft = Math.min(row, col);

        for(int i = 1; i <= maxLeft; i++) {

            // Check positions:
            // (row-1, col-1)
            // (row-2, col-2)
            // (row-3, col-3) ...
            if(board[row - i][col - i]) {
                return false;
            }
        }

        // CHECK RIGHT DIAGONAL:
        // Move diagonally upwards and right.
        // Math.min(row, board.length-col-1) gives
        // the maximum number of steps possible.
        int maxRight = Math.min(row, board.length - col - 1);

        for(int i = 1; i <= maxRight; i++) {

            // Check positions:
            // (row-1, col+1)
            // (row-2, col+2)
            // (row-3, col+3) ...
            if(board[row - i][col + i]) {
                return false;
            }
        }

        // If no queen is found in the same column
        // or either upper diagonal, the position is safe.
        return true;
    }

    public static void display(boolean[][] board) {
        // Iterate through every row.
        for(boolean[] row: board) {
            // Iterate through every cell in the row.
            for(boolean element: row) {
                // Print Q if a queen is present.
                if(element) {
                    System.out.print("Q ");
                }
                // Otherwise print X for an empty cell.
                else {
                    System.out.print("X ");
                }
            }
            System.out.println();
        }
    }
}
