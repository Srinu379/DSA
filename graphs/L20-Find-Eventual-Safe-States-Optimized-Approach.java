import java.util.*;

class Solution {

    int[] vis;
    int[] path;
    ArrayList<ArrayList<Integer>> al;
    ArrayList<Integer> ans;

    boolean dfs(int start) {

        vis[start] = 1;
        path[start] = 1;

        for (int num : al.get(start)) {

            if (vis[num] == 1) {

                if (path[num] == 1)
                    return true;
            }

            else {

                if (dfs(num))
                    return true;
            }
        }

        path[start] = 0;

        return false;
    }

    ArrayList<Integer> isCyclic(int V, ArrayList<ArrayList<Integer>> adj) {

        al = adj;

        vis = new int[V];
        path = new int[V];
        ans = new ArrayList<>();

        for (int i = 0; i < V; i++) {

            if (vis[i] == 0) {
                dfs(i);
            }
        }

        for (int i = 0; i < V; i++) {

            if (path[i] == 0)
                ans.add(i);
        }

        return ans;
    }
}