import java.util.*;

class Solution {

    void zigzag(Node root) {
        if (root == null) return;

        Queue<Node> queue = new LinkedList<>();
        queue.add(root);

        int count = 1;

        while (!queue.isEmpty()) {
            int size = queue.size();
            ArrayList<Integer> al = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                Node node = queue.poll();

                al.add(node.data);

                if (node.left != null)
                    queue.add(node.left);

                if (node.right != null)
                    queue.add(node.right);
            }

            if (count % 2 == 0)
                Collections.reverse(al);

            System.out.println(al);
            count++;
        }
    }
}