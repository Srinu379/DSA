import java.util.*;

class Solution {

    class Pair {

        int weight;
        int row;
        int col;

        Pair(int weight, int row, int col) {
            this.weight = weight;
            this.row = row;
            this.col = col;
        }
    }

    int shortestPath(int[][] grid, int[] source, int[] destination) {

        int n = grid.length;
        int m = grid[0].length;

        int[][] dis = new int[n][m];

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.weight, b.weight)
        );

        for (int i = 0; i < n; i++) {
            Arrays.fill(dis[i], Integer.MAX_VALUE);
        }

        if (grid[source[0]][source[1]] == 0 ||
            grid[destination[0]][destination[1]] == 0) {
            return -1;
        }

        dis[source[0]][source[1]] = 0;

        pq.add(new Pair(0, source[0], source[1]));

        while (!pq.isEmpty()) {

            Pair pair = pq.poll();

            int row = pair.row;
            int col = pair.col;
            int w = pair.weight;

            if (w > dis[row][col]) {
                continue;
            }

            for (int i = -1; i <= 1; i++) {

                for (int j = -1; j <= 1; j++) {

                    int row1 = row + i;
                    int col1 = col + j;

                    if (((i != 0 && j == 0) ||
                         (i == 0 && j != 0)) &&
                         row1 >= 0 && row1 < n &&
                         col1 >= 0 && col1 < m &&
                         grid[row1][col1] == 1 &&
                         dis[row1][col1] > dis[row][col] + 1) {

                        dis[row1][col1] = dis[row][col] + 1;

                        pq.add(new Pair(dis[row1][col1], row1, col1));
                    }
                }
            }
        }

        if (dis[destination[0]][destination[1]] == Integer.MAX_VALUE) {
            return -1;
        }

        return dis[destination[0]][destination[1]];
    }
}
