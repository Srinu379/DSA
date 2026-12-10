import java.util.*;

class Solution {

    int max = 0;

    int height(Node node) {
        if (node == null)
            return 0;

        int l = height(node.left);
        int r = height(node.right);

        max = Math.max(max, l + r);

        return Math.max(l, r) + 1;
    }
}