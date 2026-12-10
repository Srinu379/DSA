class Solution {

    HashMap<TreeNode, TreeNode> hm = new HashMap<>();

    TreeNode n1;
    TreeNode n2;

    public void dfs(TreeNode node, TreeNode parent, int a, int b) {

        if (node == null) {
            return;
        }

        hm.put(node, parent);

        if (node.val == a) {
            n1 = node;
        }

        if (node.val == b) {
            n2 = node;
        }

        dfs(node.left, node, a, b);
        dfs(node.right, node, a, b);
    }

    public int findDistance(TreeNode root, int a, int b) {

        dfs(root, null, a, b);

        if (n1 == null || n2 == null) {
            return -1;
        }

        Queue<TreeNode> q = new LinkedList<>();
        HashSet<TreeNode> vis = new HashSet<>();

        q.add(n1);
        vis.add(n1);

        int count = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                TreeNode curr = q.poll();

                if (curr == n2) {
                    return count;
                }

                if (curr.left != null && !vis.contains(curr.left)) {
                    q.add(curr.left);
                    vis.add(curr.left);
                }

                if (curr.right != null && !vis.contains(curr.right)) {
                    q.add(curr.right);
                    vis.add(curr.right);
                }

                TreeNode parent = hm.get(curr);

                if (parent != null && !vis.contains(parent)) {
                    q.add(parent);
                    vis.add(parent);
                }
            }

            count++;
        }

        return -1;
    }
}