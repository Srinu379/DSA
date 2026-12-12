import java.util.HashSet;

class Solution {

    HashSet<Integer> hs = new HashSet<>();

    boolean f(TreeNode node, int target) {

        if (node == null) {
            return false;
        }

        int rem = target - node.val;

        if (hs.contains(rem)) {
            return true;
        }

        hs.add(node.val);

        return f(node.left, target)
            || f(node.right, target);
    }
}
