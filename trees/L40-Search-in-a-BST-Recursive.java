class Solution {

    Node f(int value, Node node) {

        if (node == null)
            return null;

        if (node.value == value)
            return node;

        if (node.value > value) {

            Node l = f(value, node.left);

            if (l != null)
                return l;

        } else {

            Node r = f(value, node.right);

            if (r != null)
                return r;
        }

        return null;
    }
}