class Solution {

    Node f(Node node, int val) {

        if (node == null)
            return null;

        while (node != null) {

            if (node.value == val) {
                break;
            }

            else if (val > node.value) {
                node = node.right;
            }

            else {
                node = node.left;
            }
        }

        return node;
    }
}