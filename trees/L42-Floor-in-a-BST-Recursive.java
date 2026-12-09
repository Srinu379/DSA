class Solution {

    int min = -1;

    void f(Node node, int val) {

        if (node == null)
            return;

        if (node.value <= val) {

            if (min < node.value)
                min = node.value;

            f(node.right, val);

        } else {

            f(node.left, val);
        }
    }

    int floor(Node root, int val) {

        min = -1;

        f(root, val);

        return min;
    }
}