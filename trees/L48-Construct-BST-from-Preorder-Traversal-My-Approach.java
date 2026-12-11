class Solution {

    Node constructBST(int[] arr) {

        if (arr.length == 0) {
            return null;
        }

        Node Root = new Node(arr[0]);

        int i = 1;

        while (i < arr.length) {

            int data = arr[i];

            Node temp = Root;
            Node pre = null;

            while (temp != null) {

                pre = temp;

                if (data < temp.value) {
                    temp = temp.left;
                } else {
                    temp = temp.right;
                }
            }

            if (data < pre.value) {
                pre.left = new Node(data);
            } else {
                pre.right = new Node(data);
            }

            i++;
        }

        return Root;
    }
}