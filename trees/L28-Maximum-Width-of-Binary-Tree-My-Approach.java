import java.util.*;

class Solution {

    int widthOfBinaryTree(Node root) {

        if (root == null)
            return 0;

        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(root, 0));

        long maxWidth = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            long minIndex = q.peek().index;
            long first = 0;
            long last = 0;

            for (int i = 0; i < size; i++) {

                Pair p = q.poll();

                long index = p.index - minIndex;

                if (i == 0)
                    first = index;

                if (i == size - 1)
                    last = index;

                if (p.node.left != null)
                    q.add(new Pair(p.node.left, 2 * index));

                if (p.node.right != null)
                    q.add(new Pair(p.node.right, 2 * index + 1));
            }

            maxWidth = Math.max(maxWidth, last - first + 1);
        }

        return (int) maxWidth;
    }
}