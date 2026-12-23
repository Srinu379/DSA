import java.util.*;

class Solution {

    class Pair {
        int row;
        int col;

        Pair(int row, int col) {
            this.row = row;
            this.col = col;
        }
    }

    private int flag = 0;
    private List<Pair> cells = new ArrayList<>();

    private void dfs(int row, int col, char[][] arr, boolean[][] vis) {

        vis[row][col] = true;
        cells.add(new Pair(row, col));

        if (row == 0 || row == arr.length - 1 ||
            col == 0 || col == arr[0].length - 1) {
            flag = 1;
        }

        for (int i = -1; i <= 1; i++) {
            for (int j = -1; j <= 1; j++) {

                int nrow = row + i;
                int ncol = col + j;

                if (nrow >= 0 && nrow < arr.length &&
                    ncol >= 0 && ncol < arr[0].length &&
                    ((i != 0 && j == 0) || (i == 0 && j != 0)) &&
                    !vis[nrow][ncol] &&
                    arr[nrow][ncol] == 'O') {

                    dfs(nrow, ncol, arr, vis);
                }
            }
        }
    }

    public void solve(char[][] arr) {

        int n = arr.length;
        int m = arr[0].length;

        boolean[][] vis = new boolean[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {

                if (!vis[i][j] && arr[i][j] == 'O') {

                    flag = 0;
                    cells.clear();

                    dfs(i, j, arr, vis);

                    if (flag == 0) {
                        for (Pair p : cells) {
                            arr[p.row][p.col] = 'X';
                        }
                    }
                }
            }
        }
    }
}