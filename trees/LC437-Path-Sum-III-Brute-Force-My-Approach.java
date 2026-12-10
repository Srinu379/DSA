class Solution {

    int ans = 0;

    void dfs(TreeNode node, long sum, int targetSum) {

        if (node == null)
            return;

        sum = sum + node.val;

        if (sum == targetSum)
            ans++;

        dfs(node.left, sum, targetSum);
        dfs(node.right, sum, targetSum);
    }

    void f(TreeNode node, int targetSum) {

        if (node == null)
            return;

        dfs(node, 0, targetSum);

        f(node.left, targetSum);
        f(node.right, targetSum);
    }

    int pathSum(TreeNode root, int targetSum) {

        ans = 0;

        f(root, targetSum);

        return ans;
    }
}