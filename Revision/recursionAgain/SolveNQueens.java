package Revision.recursionAgain;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class SolveNQueens {
    static void main(String[] args) {
        int n = 4;
        List<List<String>> ans = solveNQueens(n);
        System.out.println(ans);
    }

    private static List<List<String>> solveNQueens(int n) {
        if (n == 0) {
            return new ArrayList<>();
        }

        char[][] board = new char[n][n];
        for (char[] curr : board) {
            Arrays.fill(curr, '.');
        }


        List<List<String>> list = new ArrayList<>();
        placeQueens(list, board, n, 0);
        return list;
    }

    private static void placeQueens(List<List<String>> list, char[][] board, int n, int row) {
        if (row == n) {
            list.add(convertBordToString(board));
            return;
        }


        for (int j = 0; j < board[0].length; j++) {
            if (isValid(board, row, j)) {
                board[row][j] = 'Q';
                placeQueens(list, board, n, row + 1);
                board[row][j] = '.';

            }
        }
    }


    private static boolean isValid(char[][] board, int i, int j) {
        for (int k = i; k >= 0; k--) {
            if (board[k][j] == 'Q') {
                return false;
            }
        }

        for (int k = i - 1, x = j - 1; k >= 0 && x >= 0; k--, x--) {
            if (board[k][x] == 'Q') return false;
        }

        for (int k = i - 1, x = j + 1; k >= 0 && x < board[0].length; k--, x++) {
            if (board[k][x] == 'Q') return false;
        }

        return true;

    }

    private static List<String> convertBordToString(char[][] board) {
        List<String> ans = new ArrayList<>();
        for (char[] curr : board) {
            ans.add(new String(curr));
        }

        return ans;
    }
}
