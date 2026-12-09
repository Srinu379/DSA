class Solution {

    Node f(Node node, Node key) {

        if (node == null)
            return key;

        Node root = node;
        Node pre = null;

        while (node != null) {

            pre = node;

            if (key.value > node.value) {

                node = node.right;

            } else {

                node = node.left;
            }
        }

        if (pre.value > key.value) {

            pre.left = key;

        } else {

            pre.right = key;
        }

        return root;
    }
}