import java.util.*;

class Solution {
    public static boolean isSafe(char[][] board, int row, int col) {

        // Same column (upar check)
        for(int i = 0; i < row; i++) {
            if(board[i][col] == 'Q') return false;
        }

        // Upper left diagonal
        for(int i = row-1, j = col-1; i >= 0 && j >= 0; i--, j--) {
            if(board[i][j] == 'Q') return false;
        }

        // Upper right diagonal
        for(int i = row-1, j = col+1; i >= 0 && j < board.length; i--, j++) {
            if(board[i][j] == 'Q') return false;
        }

        return true;
    }

    public static void helper(char[][] board, int row, List<List<String>> ans) {

        if(row == board.length) {
            List<String> temp = new ArrayList<>();

            for(int i = 0; i < board.length; i++) {
                temp.add(new String(board[i]));
            }

            ans.add(temp);
            return;
        }

        for(int col = 0; col < board.length; col++) {

            if(isSafe(board, row, col)) {
                board[row][col] = 'Q';

                helper(board, row + 1, ans);

                board[row][col] = '.';
            }
        }
    }

    public static List<List<String>> solveNQueens(int n) {
        char[][] board = new char[n][n];

        for(int i = 0; i < n; i++) {
            Arrays.fill(board[i], '.');
        }

        List<List<String>> ans = new ArrayList<>();
        helper(board, 0, ans);

        return ans;
    }
}