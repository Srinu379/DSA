class Solution {

    HashMap<Integer, TreeNode> hm = new HashMap<>();
    HashSet<TreeNode> hs = new HashSet<>();

    public void dfs(TreeNode node, int count, int k) {

        if (node == null) {
            return;
        }

        hm.put(count, node);

        if (node.left == null && node.right == null) {

            TreeNode ans = hm.get(count - k);

            if (ans != null) {
                hs.add(ans);
            }
        }

        dfs(node.left, count + 1, k);
        dfs(node.right, count + 1, k);

        hm.remove(count);
    }
}