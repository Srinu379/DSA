class Solution {

    int k = 3;
    int c = 0;

    int f(Node node) {

        if (node == null)
            return -1;

        int r = f(node.right);

        if (r != -1)
            return r;

        c++;

        if (c == k)
            return node.value;

        int l = f(node.left);
        if (l != -1)
            return l;

        return -1;
    }
}
