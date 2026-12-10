import java.util.*;

class Solution {

    Queue<Pair> Q = new LinkedList<>();
    HashMap<Integer, Integer> hm = new HashMap<>();

    int min = 0;
    int max = 0;

    void verticalSum(Node root) {

        Q.add(new Pair(root, 0));
        hm.put(0, 0);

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
                hm.put(count, node.data);
            }
            else {
                int total = hm.get(count);

                total = total + node.data;

                hm.put(count, total);
            }

            min = Math.min(min, count);
            max = Math.max(max, count);
        }

        for (int i = min; i <= max; i++) {
            System.out.println(hm.get(i));
        }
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