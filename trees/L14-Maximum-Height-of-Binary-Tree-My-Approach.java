class Solution {

    int f(Node root) {

        if (root == null)
            return 0;

        int l = f(root.left);

        int r = f(root.right);

        int max = Math.max(l, r);

        return max + 1;
    }
}