package Revision.recursionAgain;

public class WordSearch {
    static void main(String[] args) {
        char[][] board = new char[][]{{'A', 'B', 'C', 'E'}, {'S', 'F', 'C', 'S'}, {'A', 'D', 'E', 'E'}};
        String word = "ABCCED";
        boolean ans = exist(board, word);
        System.out.println(ans);
    }

    private static boolean exist(char[][] board, String word) {
        if (word.isEmpty() || board.length == 0) {
            return false;
        }

        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                char curr = board[i][j];
                if (curr == word.charAt(0)) {
                    if (valid(board, word, 0, i, j)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private static boolean valid(char[][] board, String word, int index, int row, int col) {
        if (index == word.length()) {
            return true;
        }

        if (row < 0 || row >= board.length || col < 0 || col >= board[0].length) {
            return false;
        }

        if (word.charAt(index) != board[row][col]) {
            return false;
        }

        char temp = board[row][col];
        board[row][col] = '#';
        boolean found = valid(board, word, index + 1, row - 1, col) || valid(board, word, index + 1, row + 1, col)
                || valid(board, word, index + 1, row, col - 1) || valid(board, word, index + 1, row, col + 1);
        board[row][col] = temp;

        return found;

    }
}
