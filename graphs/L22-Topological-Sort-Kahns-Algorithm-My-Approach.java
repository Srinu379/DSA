import java.util.*;

class Solution {

    ArrayList<Integer> topoSort(int v, ArrayList<ArrayList<Integer>> al) {

        int[] indegree = new int[v];
        Queue<Integer> Q = new LinkedList<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = 0; i < v; i++) {
            for (int neighbours : al.get(i)) {
                indegree[neighbours] = indegree[neighbours] + 1;
            }
        }

        for (int i = 0; i < v; i++) {
            if (indegree[i] == 0) {
                Q.add(i);
            }
        }

        while (!Q.isEmpty()) {
            int num = Q.poll();

            ans.add(num);

            for (int n : al.get(num)) {
                indegree[n] = indegree[n] - 1;

                if (indegree[n] == 0) {
                    Q.add(n);
                }
            }
        }

        if (ans.size() != v) {
            return new ArrayList<>();
        }

        return ans;
    }
}
