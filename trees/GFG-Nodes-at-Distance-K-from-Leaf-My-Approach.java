class Solution {

    HashMap<Integer, TreeNode> hm = new HashMap<>();
    HashSet<TreeNode> hs = new HashSet<>();

    public void dfs(TreeNode node, int count, int k) {

        if (node == null) {
            return;
        }

        // count represents the current node's depth.
        // hm.put(count, node) stores the node at that depth.
        hm.put(count, node);

        if (node.left == null && node.right == null) {

            // When you reach a leaf, hm.get(count - k) gives its ancestor that is k edges above it.
            TreeNode ans = hm.get(count - k);

            if (ans != null) {
                // hs prevents duplicate nodes from being added when multiple leaves have the same ancestor.
                hs.add(ans);
            }
        }

        dfs(node.left, count + 1, k);
        dfs(node.right, count + 1, k);

        // Backtracks and restores the path for the next branch.
        hm.remove(count);
    }
}