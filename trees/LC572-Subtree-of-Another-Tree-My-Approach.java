class Solution {

    boolean f(TreeNode node, TreeNode subRoot) {

        if (node == null) {
            return false;
        }

        if (node.val == subRoot.val) {

            boolean ver = find(node, subRoot);

            if (ver) {
                return true;
            }
        }

        boolean l = f(node.left, subRoot);

        if (l) {
            return true;
        }

        boolean r = f(node.right, subRoot);

        if (r) {
            return true;
        }

        return false;
    }

    boolean find(TreeNode n1, TreeNode n2) {

        if (n1 == null && n2 == null) {
            return true;
        }

        if (n1 == null || n2 == null) {
            return false;
        }

        if (n1.val != n2.val) {
            return false;
        }

        boolean l = find(n1.left, n2.left);

        if (!l) {
            return false;
        }

        boolean r = find(n1.right, n2.right);

        if (!r) {
            return false;
        }

        return true;
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        if (subRoot == null) {
            return true;
        }

        return f(root, subRoot);
    }
}