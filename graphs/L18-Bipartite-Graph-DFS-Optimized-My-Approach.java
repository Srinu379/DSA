import java.util.*;

class Solution {

    int[] arr;
    ArrayList<ArrayList<Integer>> al;

    boolean dfs(int start, int color) {

        arr[start] = color;

        for (int num : al.get(start)) {

            if (arr[num] != -1) {

                if (arr[num] == color)
                    return false;
            }

            else {

                if (!dfs(num, Math.abs(color - 1)))
                    return false;
            }
        }

        return true;
    }

    boolean isBipartite(int V, ArrayList<ArrayList<Integer>> adj) {

        al = adj;

        arr = new int[V];
        Arrays.fill(arr, -1);

        for (int i = 0; i < V; i++) {

            if (arr[i] == -1) {

                if (!dfs(i, 1))
                    return false;
            }
        }

        return true;
    }
}