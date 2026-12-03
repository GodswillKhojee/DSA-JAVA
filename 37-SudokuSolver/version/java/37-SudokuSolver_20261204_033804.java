// Last updated: 04/12/2026, 03:38:04
class Solution {
    boolean isSafe(char[][] board, int row, int col, char dig) {
        for (int j = 0; j < 9; j++) {
            if (board[row][j] == dig)
                return false;
        }

        for (int i = 0; i < 9; i++) {
            if (board[i][col] == dig)
                return false;
        }

        int sRow = (row / 3) * 3;
        int sCol = (col / 3) * 3;

        for (int i = sRow; i <= sRow + 2; i++) {
            for (int j = sCol; j <= sCol + 2; j++) {
                if (board[i][j] == dig)
                    return false;
            }
        }

        return true;
    }

    boolean solve(char[][] board, int row, int col) {
        if (row == 9)
            return true;

        int nextRow = row;
        int nextCol = col + 1;
        if (nextCol == 9) {
            nextRow = row + 1;
            nextCol = 0;
        }

        if (board[row][col] != '.') {
            return solve(board, nextRow, nextCol);
        }

        // put digit
        for (char dig = '1'; dig <= '9'; dig++) {
            if (isSafe(board, row, col, dig)) {
                board[row][col] = dig;
                if (solve(board, nextRow, nextCol))
                    return true;
                board[row][col] = '.';
            }
        }
        return false;
    }

    public void solveSudoku(char[][] board) {
        solve(board, 0,0);
    }
}