class Solution {

    boolean f(Node N1, Node N2) {

        if (N1 == null && N2 == null) {
            return true;
        }

        if (N1 == null || N2 == null) {
            return false;
        }

        if (N1.data != N2.data) {
            return false;
        }

        boolean l = f(N1.left, N2.right);

        if (!l) {
            return false;
        }

        boolean r = f(N1.right, N2.left);

        if (!r) {
            return false;
        }

        return true;
    }

    boolean isSymmetric(Node root) {

        if (root == null) {
            return true;
        }

        return f(root.left, root.right);
    }
}