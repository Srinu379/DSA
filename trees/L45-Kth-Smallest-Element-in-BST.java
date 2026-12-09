class Solution {

    int k = 3;
    int c = 0;

    int f(Node node) {

        if (node == null)
            return -1;

        int l = f(node.left);
        if (l != -1)
            return l;

        c++;

        if (c == k)
            return node.value;

        int r = f(node.right);

        if (r != -1)
            return r;

        return -1;
    }
}
