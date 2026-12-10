class Solution {

    Node f(Node root) {

        if (root == null)
            return null;

        Queue<Node> q = new LinkedList<>();
        ArrayList<Node> al = new ArrayList<>();

        q.add(root);

        // BFS correctly collects the deepest-level nodes.
        while (!q.isEmpty()) {

            int size = q.size();
            al.clear();

            for (int i = 0; i < size; i++) {

                Node node = q.poll();

                al.add(node);

                if (node.left != null)
                    q.add(node.left);

                if (node.right != null)
                    q.add(node.right);
            }
        }

        // Repeated LCA calculations correctly find their common ancestor.
        Node ans = al.get(0);

        for (int i = 1; i < al.size(); i++) {

            ans = lcs(root, ans, al.get(i));
        }

        return ans;
    }

    Node lcs(Node node, Node n1, Node n2) {

        if (node == null)
            return null;

        if (node == n1 || node == n2)
            return node;

        Node l = lcs(node.left, n1, n2);
        Node r = lcs(node.right, n1, n2);

        if (l != null && r != null)
            return node;

        if (l != null)
            return l;

        if (r != null)
            return r;

        return null;
    }
}