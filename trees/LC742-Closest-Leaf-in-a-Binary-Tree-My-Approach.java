// Your approach: Parent HashMap + BFS + Visited HashSet.
// Build a parent mapping for every node.
// Find the target node.
// Start BFS from the target.
// Explore left child, right child and parent.
// The first leaf encountered is the closest leaf.

class Solution {

    HashMap<TreeNode, TreeNode> hm = new HashMap<>();

    TreeNode target;

    public void findParent(TreeNode node, TreeNode parent, int k) {

        if (node == null) {
            return;
        }

        hm.put(node, parent);

        if (node.val == k) {
            target = node;
        }

        findParent(node.left, node, k);
        findParent(node.right, node, k);
    }

    public int findClosestLeaf(TreeNode root, int k) {

        findParent(root, null, k);

        Queue<TreeNode> q = new LinkedList<>();
        HashSet<TreeNode> vis = new HashSet<>();

        q.add(target);
        vis.add(target);

        while (!q.isEmpty()) {

            TreeNode curr = q.poll();

            if (curr.left == null && curr.right == null) {
                return curr.val;
            }

            if (curr.left != null && !vis.contains(curr.left)) {
                q.add(curr.left);
                vis.add(curr.left);
            }

            if (curr.right != null && !vis.contains(curr.right)) {
                q.add(curr.right);
                vis.add(curr.right);
            }

            if (hm.get(curr) != null && !vis.contains(hm.get(curr))) {
                q.add(hm.get(curr));
                vis.add(hm.get(curr));
            }
        }

        return -1;
    }
}