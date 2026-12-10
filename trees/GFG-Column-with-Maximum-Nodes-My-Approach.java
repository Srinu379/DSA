import java.util.*;

class Solution {

    Queue<Pair> Q = new LinkedList<>();
    HashMap<Integer, Integer> hm = new HashMap<>();

    int min = 0;
    int max = 0;
    int Max = 0;

    int maxColumn(Node root) {

        if (root == null)
            return 0;

        Q.add(new Pair(root, 0));

        while (!Q.isEmpty()) {

            Pair p = Q.poll();

            Node node = p.node;
            int count = p.count;

            if (node.left != null) {
                Q.add(new Pair(node.left, count - 1));
            }

            if (node.right != null) {
                Q.add(new Pair(node.right, count + 1));
            }

            if (!hm.containsKey(count)) {
                hm.put(count, 1);
            }
            else {
                int total = hm.get(count);
                hm.put(count, total + 1);
            }

            min = Math.min(min, count);
            max = Math.max(max, count);
        }

        int ans = min;

        for (int i = min; i <= max; i++) {

            int total = hm.get(i);

            if (total > Max) {
                Max = total;
                ans = i;
            }
        }

        return ans;
    }

    class Pair {
        Node node;
        int count;

        Pair(Node node, int count) {
            this.node = node;
            this.count = count;
        }
    }
}