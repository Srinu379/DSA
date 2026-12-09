class Solution {

    int max;
    boolean found;

    void f(Node node, int val) {

        if (node == null)
            return;

        if (node.value >= val) {

            if (!found || max > node.value) {
                max = node.value;
                found = true;
            }

            f(node.left, val);

        } else {

            f(node.right, val);
        }
    }

    int ceil(Node root, int val) {

        found = false;

        f(root, val);

        if (!found)
            return -1;

        return max;
    }
}