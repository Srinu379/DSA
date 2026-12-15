class Solution {

    HashMap<String, Integer> hm = new HashMap<>();

    List<TreeNode> ans = new ArrayList<>();

    String f(TreeNode node) {

        if (node == null) {
            return "#";
        }

        String l = f(node.left);
        String r = f(node.right);

        String s1 = node.val + "," + l + "," + r;

        if (hm.containsKey(s1)) {

            int count = hm.get(s1);

            if (count == 1) {
                ans.add(node);
            }

            hm.put(s1, count + 1);
        }
        else {
            hm.put(s1, 1);
        }

        return s1;
    }

    public List<TreeNode> findDuplicateSubtrees(TreeNode root) {

        hm = new HashMap<>();
        ans = new ArrayList<>();

        f(root);

        return ans;
    }
}
