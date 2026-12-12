import java.util.*;

class BSTIterator {

    private Stack<Node> st = new Stack<>();

    BSTIterator(Node root) {
        pushLeft(root);
    }

    private void pushLeft(Node node) {
        while (node != null) {
            st.push(node);
            node = node.left;
        }
    }

    Node next() {
        Node node = st.pop();
        pushLeft(node.right);
        return node;
    }

    boolean hasNext() {
        if (!st.empty())
            return true;
        else
            return false;
    }
}
