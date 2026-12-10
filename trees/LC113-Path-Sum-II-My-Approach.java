import java.util.*;

class Solution {

    void f(TreeNode node, int target, int total,
           List<Integer> al, List<List<Integer>> ans) {

        if (node == null)
            return;

        al.add(node.val);
        total = total + node.val;

        if (node.left == null && node.right == null) {
            if (target == total)
                ans.add(new ArrayList<>(al));
        }

        f(node.left, target, total, al, ans);

        f(node.right, target, total, al, ans);

        al.remove(al.size() - 1);
    }
}