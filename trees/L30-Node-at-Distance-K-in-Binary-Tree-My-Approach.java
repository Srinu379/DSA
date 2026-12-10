import java.util.*;

class Solution {

    List<Integer> distanceK(Node root, Node target, int k) {

        Map<Node, Node> parent = new HashMap<>();
        Queue<Node> q = new LinkedList<>();

        // Step 1: Store parent of every node
        q.add(root);
        parent.put(root, null);

        while (!q.isEmpty()) {

            Node curr = q.poll();

            if (curr.left != null) {
                parent.put(curr.left, curr);
                q.add(curr.left);
            }

            if (curr.right != null) {
                parent.put(curr.right, curr);
                q.add(curr.right);
            }
        }

        // Step 2: BFS starting from target
        Set<Node> visited = new HashSet<>();

        q.add(target);
        visited.add(target);

        int distance = 0;

        while (!q.isEmpty() && distance < k) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                Node curr = q.poll();

                // Move left
                if (curr.left != null && !visited.contains(curr.left)) {
                    visited.add(curr.left);
                    q.add(curr.left);
                }

                // Move right
                if (curr.right != null && !visited.contains(curr.right)) {
                    visited.add(curr.right);
                    q.add(curr.right);
                }

                // Move to parent
                Node p = parent.get(curr);

                if (p != null && !visited.contains(p)) {
                    visited.add(p);
                    q.add(p);
                }
            }

            distance++;
        }

        // Nodes remaining in queue are exactly K distance away
        List<Integer> result = new ArrayList<>();

        while (!q.isEmpty()) {
            result.add(q.poll().data);
        }

        return result;
    }
}