class Codec {

    StringBuilder sb = new StringBuilder();
    String[] pre;
    int i = 0;

    // SERIALIZATION

    void f(Node node) {

        if (node == null) {
            sb.append("N,");
            return;
        }

        sb.append(node.value).append(",");

        f(node.left);
        f(node.right);
    }

    public String serialize(Node root) {

        sb.setLength(0);

        f(root);

        return sb.toString();
    }


    // DESERIALIZATION

    Node f(Node node, int l) {

        if (pre[i].equals("N")) {
            i++;
            return node;
        }

        if (node == null) {
            node = new Node(Integer.parseInt(pre[i]));
        }
        else {
            if (l == 1) {
                node.left = new Node(Integer.parseInt(pre[i]));
                node = node.left;
            }
            else {
                node.right = new Node(Integer.parseInt(pre[i]));
                node = node.right;
            }
        }

        i++;

        f(node, 1); // Left
        f(node, 0); // Right

        return node;
    }

    public Node deserialize(String data) {

        pre = data.split(",");
        i = 0;

        return f(null, 1);
    }
}