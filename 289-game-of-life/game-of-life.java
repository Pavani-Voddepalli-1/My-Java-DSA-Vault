class Solution {
    public void gameOfLife(int[][] board) {
        int m = board.length, n = board[0].length;
        int[] d = {-1, 0, 1};
        for (int r = 0; r < m; r++) {
            for (int c = 0; c < n; c++) {
                int live = 0;
                for (int dr : d) for (int dc : d) {
                    if (dr == 0 && dc == 0) continue;
                    int nr = r + dr, nc = c + dc;
                    if (nr >= 0 && nr < m && nc >= 0 && nc < n && board[nr][nc] % 2 == 1) live++;
                }
                if ((board[r][c] == 1 && (live == 2 || live == 3)) || (board[r][c] == 0 && live == 3)) {
                    board[r][c] += 2;
                }
            }
        }
        for (int r = 0; r < m; r++) for (int c = 0; c < n; c++) board[r][c] /= 2;
    }
}