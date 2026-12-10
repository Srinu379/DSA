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

    ArrayList<Integer> bottomView(Node root) {

        HashMap<Integer, ArrayList<Integer>> hm = new HashMap<>();
        Queue<Pair> queue = new LinkedList<>();

        int min = 0;
        int max = 0;

        if (root == null) {
            return new ArrayList<>();
        }

        queue.add(new Pair(root, 0));

        while (!queue.isEmpty()) {

            Pair pair = queue.poll();

            Node node = pair.node;
            int count = pair.count;

            min = Math.min(min, count);
            max = Math.max(max, count);

            ArrayList<Integer> al;

            if (hm.containsKey(count)) {

                al = hm.get(count);
                al.add(node.data);

            } else {

                al = new ArrayList<>();
                al.add(node.data);
                hm.put(count, al);
            }

            if (node.left != null) {
                queue.add(new Pair(node.left, count - 1));
            }

            if (node.right != null) {
                queue.add(new Pair(node.right, count + 1));
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = min; i <= max; i++) {
            ArrayList<Integer> al = hm.get(i);
            ans.add(al.get(al.size() - 1));
        }

        return ans;
    }
}