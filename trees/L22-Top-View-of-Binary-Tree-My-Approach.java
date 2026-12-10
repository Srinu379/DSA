import java.util.*;

class Pair {
    Node node;
    int count;

    Pair(Node node, int count) {
        this.node = node;
        this.count = count;
    }
}

class Solution {

    void f(Node root) {

        if (root == null) {
            return;
        }

        HashMap<Integer, Integer> hm = new HashMap<>();
        Queue<Pair> queue = new LinkedList<>();

        int min = 0;
        int max = 0;

        queue.add(new Pair(root, 0));

        while (!queue.isEmpty()) {

            Pair pair = queue.poll();

            Node node = pair.node;
            int count = pair.count;

            min = Math.min(min, count);
            max = Math.max(max, count);

            if (!hm.containsKey(count)) {
                hm.put(count, node.data);
            }

            if (node.left != null) {
                queue.add(new Pair(node.left, count - 1));
            }

            if (node.right != null) {
                queue.add(new Pair(node.right, count + 1));
            }
        }

        for (int i = min; i <= max; i++) {
            System.out.println(hm.get(i));
        }
    }
}