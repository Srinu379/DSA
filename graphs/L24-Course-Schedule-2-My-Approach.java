import java.util.*;

class Solution {

    public int[] findOrder(int numCourses, int[][] prerequisites) {

        int v = numCourses;
        int[] indegree = new int[v];

        Queue<Integer> Q = new LinkedList<>();
        ArrayList<ArrayList<Integer>> al = new ArrayList<>();
        ArrayList<Integer> ans = new ArrayList<>();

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
            ans.add(num);

            for (int n : al.get(num)) {

                indegree[n] = indegree[n] - 1;

                if (indegree[n] == 0) {
                    Q.add(n);
                }
            }
        }

        if (count == 0) {

            int[] result = new int[v];

            for (int i = 0; i < v; i++) {
                result[i] = ans.get(i);
            }

            return result;

        } else {
            return new int[0];
        }
    }
}
