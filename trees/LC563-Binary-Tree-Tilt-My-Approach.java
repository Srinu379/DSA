class Solution {

    int total = 0;

    public int findTilt(TreeNode root) {
        total = 0;
        f(root);
        return total;
    }

    int f(TreeNode node) {

        if (node == null)
            return 0;

        int l = f(node.left);
        int r = f(node.right);

        int tilt = Math.abs(l - r);

        total = total + tilt;

        return l + r + node.val;
    }
}