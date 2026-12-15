class Solution {

    HashMap<String, Integer> hm = new HashMap<>();

    String f(TreeNode node) {

        if (node == null) {
            return "#";
        }

        String l = f(node.left);
        String r = f(node.right);

        String s1 = node.val + "," + l + "," + r;

        if (hm.containsKey(s1)) {
            int count = hm.get(s1);
            hm.put(s1, count + 1);
        }
        else {
            hm.put(s1, 1);
        }

        return s1;
    }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {

        hm = new HashMap<>();

        f(root);

        String s1 = f(subRoot);

        return hm.containsKey(s1);
    }
}
