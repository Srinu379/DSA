import java.util.*;

class Solution {

    boolean isCyclic(int v, ArrayList<ArrayList<Integer>> al) {

        int[] indegree = new int[v];
        Queue<Integer> Q = new LinkedList<>();

        int count = v;

        for (int i = 0; i < v; i++) {
            for (int neighbours : al.get(i)) {
                indegree[neighbours] = indegree[neighbours] + 1;
            }
        }

        for (int i = 0; i < v; i++) {
            if (indegree[i] == 0) {
                count--;
                Q.add(i);
            }
        }

        while (!Q.isEmpty()) {
            int num = Q.poll();

            for (int n : al.get(num)) {
                indegree[n] = indegree[n] - 1;

                if (indegree[n] == 0) {
                    count--;
                    Q.add(n);
                }
            }
        }

        return count != 0;
    }
}
