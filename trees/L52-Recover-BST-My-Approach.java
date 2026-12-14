class Solution {

    Node pre = null;
    Node first = null;
    Node second = null;

    void f(Node node) {

        if (node == null) {
            return;
        }

        f(node.left);

        if (pre != null && pre.val > node.val) {

            if (first == null) {
                first = pre;
                second = node;
            }
            else {
                second = node;
            }
        }

        pre = node;

        f(node.right);
    }

    void recoverTree(Node root) {

        pre = null;
        first = null;
        second = null;

        f(root);

        if (first != null && second != null) {

            int temp = first.val;
            first.val = second.val;
            second.val = temp;
        }
    }
}