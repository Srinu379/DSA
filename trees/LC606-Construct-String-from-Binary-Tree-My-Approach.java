class Solution {

    StringBuilder str = new StringBuilder();
    TreeNode root;

    void f(TreeNode node) {

        if (node == null) {
            return;
        }

        if (str.length() == 0) {
            str.append(node.val);
        }
        else {
            str.append("(");
            str.append(node.val);
        }

        f(node.left);

        if (node.left == null && node.right != null) {
            str.append("(");
            str.append(")");
        }

        f(node.right);

        if (root != node) {
            str.append(")");
        }
    }

    public String tree2str(TreeNode root) {

        str = new StringBuilder();
        this.root = root;

        f(root);

        return str.toString();
    }
}
