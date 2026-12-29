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

    public List<Integer> shortestPath(int n, int m, int[][] edges) {

        ArrayList<ArrayList<Pair>> al = new ArrayList<>();
        ArrayList<Integer> ans = new ArrayList<>();

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a.weight, b.weight)
        );

        int[] dis = new int[n + 1];
        int[] arr = new int[n + 1];

        Arrays.fill(dis, Integer.MAX_VALUE);

        for (int i = 0; i <= n; i++) {
            al.add(new ArrayList<>());
        }

        for (int[] edge : edges) {

            int u = edge[0];
            int v = edge[1];
            int w = edge[2];

            al.get(u).add(new Pair(w, v));
            al.get(v).add(new Pair(w, u));
        }

        int src = 1;
        int dest = n;

        dis[src] = 0;
        arr[src] = 0;

        pq.add(new Pair(0, src));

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

                    arr[node1] = node;

                    dis[node1] = dis[node] + w1;

                    pq.add(new Pair(dis[node1], node1));
                }
            }
        }

        if (dis[dest] == Integer.MAX_VALUE) {
            ans.add(-1);
            return ans;
        }

        int i = dest;

        while (i != 0) {

            ans.add(i);
            i = arr[i];
        }

        Collections.reverse(ans);

        ans.add(0, dis[dest]);

        return ans;
    }
}
