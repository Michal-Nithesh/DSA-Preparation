
package Recursion.Backtracking;

public class NKnights {

    public static void main(String[] args) {

        int n = 4; // Size of the chessboard
        boolean[][] board = new boolean[n][n];

        // Place 4 knights on a 4x4 chessboard
        Knights(board, 0, 0, 4);
    }

    // Recursive function to place N knights on the chessboard
    public static void Knights(boolean[][] board, int row, int col, int knights) {

        // Base case: All knights have been placed successfully
        if (knights == 0) {
            display(board);
            System.out.println();
            return;
        }

        // Base case: All cells have been checked
        if (row == board.length - 1 && col == board[0].length) {
            return;
        }

        // If we reach the end of a row, move to the next row
        if (col == board[0].length) {
            Knights(board, row + 1, 0, knights);
            return;
        }

        // OPTION 1: Place a knight at the current position
        if (isSafe(board, row, col)) {

            board[row][col] = true;

            // Recursively place the remaining knights
            Knights(board, row, col + 1, knights - 1);

            // Backtracking: Remove the knight
            board[row][col] = false;
        }

        // OPTION 2: Skip the current cell
        Knights(board, row, col + 1, knights);
    }

    // Checks whether placing a knight at the given position is safe
    private static boolean isSafe(boolean[][] board, int row, int col) {

        // All 8 possible moves of a knight
        int[][] moves = {
                {-2, -1},
                {-2,  1},
                {-1, -2},
                {-1,  2},
                { 1, -2},
                { 1,  2},
                { 2, -1},
                { 2,  1}
        };

        // Check whether any existing knight can attack this position
        for (int[] move : moves) {

            int r = row + move[0];
            int c = col + move[1];

            // Check board boundaries and whether a knight exists
            if (r >= 0 && r < board.length &&
                    c >= 0 && c < board[0].length) {

                if (board[r][c]) {
                    return false;
                }
            }
        }

        // No knight can attack this position
        return true;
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
