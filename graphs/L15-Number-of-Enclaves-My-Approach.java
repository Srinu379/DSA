int flag = 0;
int count = 0;
int ans = 0;

void dfs(int row, int col, int[][] arr, int[][] vis) {

    vis[row][col] = 1;
    count++;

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
                vis[nrow][ncol] == 0 &&
                arr[nrow][ncol] == 1) {

                dfs(nrow, ncol, arr, vis);
            }
        }
    }
}

int n = arr.length;
int m = arr[0].length;

int[][] vis = new int[n][m];

for (int i = 0; i < n; i++) {

    for (int j = 0; j < m; j++) {

        if (vis[i][j] == 0 && arr[i][j] == 1) {

            flag = 0;
            count = 0;

            dfs(i, j, arr, vis);

            if (flag == 0)
                ans += count;
        }
    }
}

return ans;