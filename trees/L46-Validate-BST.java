class Solution {

    boolean f(Node node, long min, long max) {

        if (node == null)
            return true;

        Queue<Pair> q = new LinkedList<>();

        q.add(new Pair(node, min, max));

        while (!q.isEmpty()) {

            Pair pair = q.poll();

            node = pair.node;
            min = pair.min;
            max = pair.max;

            if (node.left != null)
                q.add(new Pair(node.left, min, (long) node.value - 1));

            if (node.right != null)
                q.add(new Pair(node.right, (long) node.value + 1, max));

            if (node.value < min || node.value > max) {
                return false;
            }
        }

        return true;
    }

    boolean isValidBST(Node root) {
        return f(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }
}

class Pair {

    Node node;
    long min;
    long max;

    Pair(Node node, long min, long max) {
        this.node = node;
        this.min = min;
        this.max = max;
    }
}
