class Solution {

    ArrayList<TreeNode> al = new ArrayList<>();

    void dfs(TreeNode node) {

        if (node == null) return;

        al.add(node);

        dfs(node.left);
        dfs(node.right);
    }

    void f(ArrayList<TreeNode> al) {

        TreeNode node = al.get(0);

        for (int i = 1; i < al.size(); i++) {

            node.left = null;
            node.right = al.get(i);

            node = node.right;
        }

        node.left = null;
        node.right = null;
    }

    public void flatten(TreeNode root) {

        al.clear();

        if (root == null) return;

        dfs(root);

        f(al);
    }
}