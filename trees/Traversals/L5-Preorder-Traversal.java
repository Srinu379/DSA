class Solution {

    void preorder(Node node) {

        if (node == null)
            return;

        System.out.print(node.data);

        preorder(node.left);

        preorder(node.right);
    }
}
