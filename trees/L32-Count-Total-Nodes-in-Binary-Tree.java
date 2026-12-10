int count = 0;

public void countNodes(TreeNode root) {

    if (root == null) {
        return;
    }

    count++;

    countNodes(root.left);
    countNodes(root.right);
}