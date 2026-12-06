class Solution {
    int[] dx = {-1, 0, 1, 0};
    int[] dy = {0, 1, 0, -1};
    public boolean exist(char[][] board, String word) {
        int n = board.length;
        int m = board[0].length;
        int[][] vis = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (board[i][j] == word.charAt(0)) {
                    vis[i][j] = 1;
                    if (backtrack(board, word, vis, i, j, 1)) {
                        return true;
                    }
                    vis[i][j] = 0;
                }
            }
        }
        return false;
    }
    public boolean backtrack(char[][] board, String word,int[][] vis, int row, int col, int k) {
        if (k == word.length()) {
            return true;
        }
        int n = board.length;
        int m = board[0].length;
        for (int i = 0; i < 4; i++) {
            int newr = row + dx[i];
            int newc = col + dy[i];
            if (newr >= 0 && newr < n && newc >= 0 && newc < m && board[newr][newc] == word.charAt(k) && vis[newr][newc] == 0) {
                vis[newr][newc] = 1;
                if (backtrack(board, word, vis, newr, newc, k + 1)) {
                    return true;
                }
                vis[newr][newc] = 0;
            }
        }
        return false;
    }
}