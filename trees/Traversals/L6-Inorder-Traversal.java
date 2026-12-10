class Solution {

    void inorder(Node node) {

        if (node == null)
            return;

        inorder(node.left);

        System.out.print(node.data);

        inorder(node.right);
    }
}
