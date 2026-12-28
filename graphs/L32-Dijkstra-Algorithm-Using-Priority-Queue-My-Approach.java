import java.util.*;

class Solution {

    class Pair {

        int weight;
        int node;

        Pair(int weight, int node) {
            this.weight = weight;
            this.node = node;
        }
    }

    public int[] dijkstra(int V, int[][] edges, int src) {

        ArrayList<ArrayList<Pair>> al = new ArrayList<>();

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.weight, b.weight)
        );

        int[] dis = new int[V];
        Arrays.fill(dis, Integer.MAX_VALUE);

        for (int i = 0; i < V; i++) {

            al.add(new ArrayList<>());
        }

        for (int[] arr : edges) {

            int u = arr[0];
            int v = arr[1];
            int w = arr[2];

            al.get(u).add(new Pair(w, v));
            al.get(v).add(new Pair(w, u));
        }

        pq.add(new Pair(0, src));
        dis[src] = 0;

        while (!pq.isEmpty()) {

            Pair pair = pq.poll();

            int node = pair.node;
            int w = pair.weight;

            if (w > dis[node]) {
                continue;
            }

            for (Pair pair1 : al.get(node)) {

                int node1 = pair1.node;
                int w1 = pair1.weight;

                if (dis[node1] > dis[node] + w1) {

                    dis[node1] = dis[node] + w1;

                    pq.add(new Pair(dis[node1], node1));
                }
            }
        }

        return dis;
    }
}
