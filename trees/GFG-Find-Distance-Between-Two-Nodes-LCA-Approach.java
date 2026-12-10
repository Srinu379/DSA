class Solution {

    Node lca(Node root, int n1, int n2) {

        if (root == null || root.data == n1 || root.data == n2)
            return root;

        Node l = lca(root.left, n1, n2);
        Node r = lca(root.right, n1, n2);

        if (l != null && r != null)
            return root;

        if (l != null)
            return l;

        return r;
    }

    int distance(Node node, int tar) {

        if (node == null)
            return -1;

        if (node.data == tar)
            return 0;

        int l = distance(node.left, tar);

        if (l != -1)
            return l + 1;

        int r = distance(node.right, tar);

        if (r != -1)
            return r + 1;

        return -1;
    }

    int findDistance(Node root, int n1, int n2) {

        Node ancestor = lca(root, n1, n2);

        int l = distance(ancestor, n1);
        int r = distance(ancestor, n2);

        return l + r;
    }
}