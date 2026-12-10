class Solution {

    int f(Node node) {
        if (node == null) {
            return 0;
        }

        int l = f(node.left);

        if (l == -1)
            return -1;

        int r = f(node.right);

        if (r == -1)
            return -1;

        if (Math.abs(l - r) > 1)
            return -1;

        return Math.max(l, r) + 1;
    }
}