import java.util.*;

public class L6_DFS {

    public static void dfs(int num, ArrayList<ArrayList<Integer>> adj, int[] vis) {

        vis[num] = 1;

        System.out.print(num + " ");

        for (int n : adj.get(num)) {

            if (vis[n] == 0) {
                dfs(n, adj, vis);
            }
        }
    }

    public static void main(String[] args) {

        int vertices = 5;

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();

        for (int i = 0; i <= vertices; i++) {
            adj.add(new ArrayList<>());
        }

        // Undirected graph
        adj.get(1).add(2);
        adj.get(1).add(3);
        adj.get(2).add(1);
        adj.get(2).add(4);
        adj.get(3).add(1);
        adj.get(3).add(5);
        adj.get(4).add(2);
        adj.get(5).add(3);

        int[] vis = new int[vertices + 1];

        dfs(1, adj, vis);
    }
}