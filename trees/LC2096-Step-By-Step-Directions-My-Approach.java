class Solution {

    StringBuilder sb = new StringBuilder();

    TreeNode lcs(TreeNode node, int n1, int n2) {

        if (node == null) {
            return null;
        }

        if (node.val == n1 || node.val == n2) {
            return node;
        }

        TreeNode l = lcs(node.left, n1, n2);
        TreeNode r = lcs(node.right, n1, n2);

        if (l != null && r != null) {
            return node;
        }

        if (l != null) {
            return l;
        }

        if (r != null) {
            return r;
        }

        return null;
    }

    boolean f(TreeNode node, int n1) {

        if (node == null) {
            return false;
        }

        if (node.val == n1) {
            return true;
        }

        sb.append('U');

        boolean l = f(node.left, n1);

        if (l == true) {
            return true;
        }

        boolean r = f(node.right, n1);

        if (r == true) {
            return true;
        }

        sb.deleteCharAt(sb.length() - 1);

        return false;
    }

    boolean f(TreeNode node, int n2, String ch) {

        if (node == null) {
            return false;
        }

        if (!ch.isEmpty()) {
            sb.append(ch);
        }

        if (node.val == n2) {
            return true;
        }

        boolean l = f(node.left, n2, "L");

        if (l == true) {
            return true;
        }

        boolean r = f(node.right, n2, "R");

        if (r == true) {
            return true;
        }

        if (!ch.isEmpty()) {
            sb.deleteCharAt(sb.length() - 1);
        }

        return false;
    }

    public String getDirections(TreeNode root, int startValue, int destValue) {

        sb.setLength(0);

        TreeNode node = lcs(root, startValue, destValue);

        f(node, startValue);

        f(node, destValue, "");

        return sb.toString();
    }
}