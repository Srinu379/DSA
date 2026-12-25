import java.util.*;

class Solution {

    int[] vis;
    int[] path;
    int[] parent;
    int[] cycle;

    ArrayList<ArrayList<Integer>> al;
    HashSet<Integer> hs;
    ArrayList<Integer> ans;

    void dfs(int start, int par) {

        vis[start] = 1;
        path[start] = 1;
        parent[start] = par;

        for (int num : al.get(start)) {

            if (vis[num] == 0) {

                dfs(num, start);
            }

            else if (path[num] == 1) {

                int temp = start;

                while (temp != num) {

                    cycle[temp] = 1;
                    temp = parent[temp];
                }

                cycle[num] = 1;
            }
        }

        path[start] = 0;
    }

    List<Integer> eventualSafeNodes(int V, ArrayList<ArrayList<Integer>> adj) {

        al = adj;

        vis = new int[V];
        path = new int[V];
        parent = new int[V];
        cycle = new int[V];

        hs = new HashSet<>();
        ans = new ArrayList<>();

        // Cycle detection: process every component

        for (int i = 0; i < V; i++) {

            if (vis[i] == 0) {
                dfs(i, -1);
            }
        }

        // Check whether any cycle exists

        boolean flag = false;

        for (int i = 0; i < V; i++) {

            if (cycle[i] == 1) {
                flag = true;
                break;
            }
        }

        if (!flag) {

            for (int i = 0; i < V; i++) {
                ans.add(i);
            }

            return ans;
        }

        // First loop: Add all cycle vertices

        for (int i = 0; i < V; i++) {

            if (cycle[i] == 1) {
                hs.add(i);
            }
        }

        // Second loop: Add indirectly unsafe vertices

        boolean changed = true;

        while (changed) {

            changed = false;

            for (int i = 0; i < V; i++) {

                if (!hs.contains(i)) {

                    for (int num : al.get(i)) {

                        if (hs.contains(num)) {

                            hs.add(i);
                            changed = true;
                            break;
                        }
                    }
                }
            }
        }

        // Third loop: Add eventual safe vertices

        for (int i = 0; i < V; i++) {

            if (!hs.contains(i)) {
                ans.add(i);
            }
        }

        return ans;
    }
}