import java.util.*;

class Solution {

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        int v = numCourses;
        int[] indegree = new int[v];

        Queue<Integer> Q = new LinkedList<>();
        ArrayList<ArrayList<Integer>> al = new ArrayList<>();

        int count = v;

        for (int i = 0; i < v; i++) {
            al.add(new ArrayList<>());
        }

        for (int[] arr : prerequisites) {

            int a = arr[0];
            int b = arr[1];

            indegree[a] = indegree[a] + 1;
            al.get(b).add(a);
        }

        for (int i = 0; i < v; i++) {

            if (indegree[i] == 0) {
                Q.add(i);
            }
        }

        while (!Q.isEmpty()) {

            int num = Q.poll();
            count--;

            for (int n : al.get(num)) {

                indegree[n] = indegree[n] - 1;

                if (indegree[n] == 0) {
                    Q.add(n);
                }
            }
        }

        if (count == 0) {
            return true;
        } else {
            return false;
        }
    }
}
