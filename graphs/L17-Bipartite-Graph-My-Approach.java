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
    boolean[] vis;

    ArrayList<ArrayList<Integer>> al;

    Queue<Pair> Q = new LinkedList<>();

    boolean bfs(int start) {

        arr[start] = 1;
        vis[start] = true;

        Q.add(new Pair(start, 1));

        while (!Q.isEmpty()) {

            Pair pair = Q.poll();

            for (int num : al.get(pair.node)) {

                if (vis[num]) {

                    if (pair.color == arr[num]) {
                        return false;
                    }
                }

                else {

                    int color = Math.abs(pair.color - 1);

                    Q.add(new Pair(num, color));

                    vis[num] = true;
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
        vis = new boolean[V];

        for (int i = 0; i < V; i++) {

            if (!vis[i]) {

                if (!bfs(i)) {
                    return false;
                }
            }
        }

        return true;
    }
}