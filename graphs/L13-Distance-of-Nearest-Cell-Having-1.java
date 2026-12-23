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

    public int[][] nearest(int[][] arr) {

        Queue<Pair> q = new LinkedList<>();

        boolean[][] visited = new boolean[arr.length][arr[0].length];

        for (int i = 0; i < arr.length; i++) {

            for (int j = 0; j < arr[0].length; j++) {

                if (arr[i][j] == 1) {

                    q.add(new Pair(i, j));
                    visited[i][j] = true;
                    arr[i][j] = 0;
                }
            }
        }

        int level = 1;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                Pair pair = q.poll();

                int row = pair.row;
                int col = pair.col;

                for (int i1 = -1; i1 <= 1; i1++) {

                    for (int j1 = -1; j1 <= 1; j1++) {

                        if (row + i1 >= 0 &&
                            row + i1 < arr.length &&
                            col + j1 >= 0 &&
                            col + j1 < arr[0].length &&
                            ((i1 != 0 && j1 == 0) ||
                             (i1 == 0 && j1 != 0)) &&
                            !visited[row + i1][col + j1]) {

                            q.add(new Pair(row + i1, col + j1));

                            visited[row + i1][col + j1] = true;

                            arr[row + i1][col + j1] = level;
                        }
                    }
                }
            }

            level++;
        }

        return arr;
    }

}