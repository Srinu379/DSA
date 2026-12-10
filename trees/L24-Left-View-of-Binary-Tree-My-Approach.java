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

    ArrayList<Integer> leftView(Node root) {

        HashMap<Integer, Integer> hm = new HashMap<>();
        Queue<Pair> queue = new LinkedList<>();

        ArrayList<Integer> ans = new ArrayList<>();

        if (root == null) {
            return ans;
        }

        queue.add(new Pair(root, 1));

        while (!queue.isEmpty()) {

            Pair pair = queue.poll();

            Node node = pair.node;
            int count = pair.count;

            if (!hm.containsKey(count)) {
                hm.put(count, node.data);
            }

            if (node.left != null) {
                queue.add(new Pair(node.left, count + 1));
            }

            if (node.right != null) {
                queue.add(new Pair(node.right, count + 1));
            }
        }

        for (int i = 1; i <= hm.size(); i++) {
            ans.add(hm.get(i));
        }

        return ans;
    }
}