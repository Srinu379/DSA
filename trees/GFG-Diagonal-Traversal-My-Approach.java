import java.util.*;

class Solution {

    Queue<Pair> Q = new LinkedList<>();
    HashMap<Integer, ArrayList<Integer>> hm = new HashMap<>();

    int min = 0;
    int max = 0;

    List<List<Integer>> diagonalTraversal(Node root) {

        List<List<Integer>> ans = new ArrayList<>();

        if (root == null)
            return ans;

        Q.add(new Pair(root, 0));

        while (!Q.isEmpty()) {

            Pair p = Q.poll();

            Node node = p.node;
            int count = p.count;

            if (node.left != null) {
                Q.add(new Pair(node.left, count + 1));
            }

            if (node.right != null) {
                Q.add(new Pair(node.right, count));
            }

            if (!hm.containsKey(count)) {
                ArrayList<Integer> al = new ArrayList<>();
                al.add(node.data);
                hm.put(count, al);
            }
            else {
                ArrayList<Integer> al = hm.get(count);
                al.add(node.data);
                hm.put(count, al);
            }

            min = Math.min(min, count);
            max = Math.max(max, count);
        }

        for (int i = min; i <= max; i++) {
            ans.add(hm.get(i));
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