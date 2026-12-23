import java.util.*;

class Solution {

    class Pair {
        int node;
        int color;

        Pair(int node, int color) {
            this.node = node;
            this.color = color;
        }
    }

    int[] arr;

    ArrayList<ArrayList<Integer>> al;

    Queue<Pair> Q = new LinkedList<>();

    boolean bfs(int start) {

        arr[start] = 1;

        Q.add(new Pair(start, 1));

        while (!Q.isEmpty()) {

            Pair pair = Q.poll();

            for (int num : al.get(pair.node)) {

                if (arr[num] != -1) {

                    if (pair.color == arr[num]) {
                        return false;
                    }
                }

                else {

                    int color = Math.abs(pair.color - 1);

                    Q.add(new Pair(num, color));

                    arr[num] = color;
                }
            }
        }

        return true;
    }

    boolean isBipartite(int V, ArrayList<ArrayList<Integer>> adj) {

        Q.clear();

        al = adj;

        arr = new int[V];
        Arrays.fill(arr, -1);

        for (int i = 0; i < V; i++) {

            if (arr[i] == -1) {

                if (!bfs(i)) {
                    return false;
                }
            }
        }

        return true;
    }
}