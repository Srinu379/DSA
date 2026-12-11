class Solution {

    int i = 0;

    Node f(int[] arr, int max) {

        if (i >= arr.length) {
            return null;
        }

        int data = arr[i];

        if (data <= max) {

            Node node = new Node(data);

            i = i + 1;

            node.left = f(arr, node.data - 1);

            node.right = f(arr, max);

            return node;
        }

        return null;
    }

    Node constructBST(int[] arr) {

        if (arr.length == 0) {
            return null;
        }

        i = 0;

        return f(arr, Integer.MAX_VALUE);
    }
}