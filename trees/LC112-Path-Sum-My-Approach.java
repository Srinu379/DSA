class Solution {

    boolean f(TreeNode node, int target, int total) {

        if (node == null)
            return false;

        total = total + node.val;

        boolean l = f(node.left, target, total);

        if (l == true)
            return true;

        boolean r = f(node.right, target, total);

        if (r == true)
            return true;

        if (node.left == null && node.right == null) {
            if (target == total)
                return true;
        }

        return false;
    }
}