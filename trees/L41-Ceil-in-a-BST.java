class Solution {

    int f(Node node, int key) {

        int max = -1;

        while (node != null) {

            if (node.value >= key) {

                max = node.value;

                node = node.left;

            } else {

                node = node.right;
            }
        }

        return max;
    }
}