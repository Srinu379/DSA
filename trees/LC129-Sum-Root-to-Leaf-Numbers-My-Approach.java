class Solution {

    int total = 0;

    void f(TreeNode node, int Num) {

        if (node == null)
            return;

        Num = Num * 10 + node.data;

        f(node.left, Num);

        f(node.right, Num);

        if (node.left == null && node.right == null) {
            total = total + Num;
        }
    }

    int sumNumbers(TreeNode root) {

        total = 0;
        f(root, 0);

        return total;
    }
}