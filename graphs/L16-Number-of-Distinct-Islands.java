import java.util.*;

class Solution {

    boolean[][] vis;
    int[][] arr;
    StringBuilder sb;
    HashSet<String> hs = new HashSet<>();

    void dfs(int row, int col) {

        vis[row][col] = true;

        for (int i = -1; i <= 1; i++) {

            for (int j = -1; j <= 1; j++) {

                int nrow = row + i;
                int ncol = col + j;

                if (nrow >= 0 && nrow < arr.length &&
                    ncol >= 0 && ncol < arr[0].length &&
                    ((i != 0 && j == 0) || (i == 0 && j != 0)) &&
                    !vis[nrow][ncol] &&
                    arr[nrow][ncol] == 1) {

                    sb.append(i);
                    sb.append(j);

                    dfs(nrow, ncol);

                    sb.append("b");
                }
            }
        }
    }

    public int countDistinctIslands(int[][] grid) {

        arr = grid;

        int n = arr.length;
        int m = arr[0].length;

        vis = new boolean[n][m];
        hs.clear();

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < m; j++) {

                if (!vis[i][j] && arr[i][j] == 1) {

                    sb = new StringBuilder();

                    sb.append("s");

                    dfs(i, j);

                    hs.add(sb.toString());
                }
            }
        }

        return hs.size();
    }
}