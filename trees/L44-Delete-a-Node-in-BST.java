class Solution {

    Node insert(Node node, Node key) {

        if (node == null) return key;

        Node root = node;
        Node pre = null;

        while (node != null) {
            pre = node;

            if (key.value > node.value)
                node = node.right;
            else
                node = node.left;
        }

        if (pre.value > key.value)
            pre.left = key;
        else
            pre.right = key;

        return root;
    }

    Node f(Node root, Node key) {

        if (root == null) return null;

        Node node = root;
        Node pre = null;

        while (node != null) {

            if (node.value == key.value) break;

            pre = node;

            if (key.value > node.value)
                node = node.right;
            else
                node = node.left;
        }

        if (node == null) return root;

        // Case 1: No children
        if (node.left == null && node.right == null) {

            if (pre == null) return null;

            if (pre.left == node)
                pre.left = null;
            else
                pre.right = null;
        }

        // Case 2: Two children
        else if (node.left != null && node.right != null) {

            if (pre == null)
                root = node.left;
            else if (pre.left == node)
                pre.left = node.left;
            else
                pre.right = node.left;

            insert(node.left, node.right);
        }

        // Case 3: One child
        else {

            Node child;

            if (node.left != null)
                child = node.left;
            else
                child = node.right;

            if (pre == null)
                root = child;
            else if (pre.left == node)
                pre.left = child;
            else
                pre.right = child;
        }

        return root;
    }
}
