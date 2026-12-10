// Using HashMap instead of linear search to find the index in inorder
// Other version uses linear search

int j = 0;

HashMap<Integer, Integer> hm = new HashMap<>();

Node f(int[] pre, int[] in, int min, int max, boolean l, Node node) {

    if (min > max) return node;

    if (min == max) {

        if (node == null) {
            node = new Node(pre[j]);
        }
        else if (l) {
            node.left = new Node(pre[j]);
            node = node.left;
        }
        else {
            node.right = new Node(pre[j]);
            node = node.right;
        }

        j++;
        return node;
    }

    int index = hm.get(pre[j]);

    if (node == null) {
        node = new Node(pre[j]);
    }
    else {
        if (l) {
            node.left = new Node(pre[j]);
            node = node.left;
        }
        else {
            node.right = new Node(pre[j]);
            node = node.right;
        }
    }

    j++;

    f(pre, in, min, index - 1, true, node);
    f(pre, in, index + 1, max, false, node);

    return node;
}

public Node buildTree(int[] pre, int[] in) {

    j = 0;
    hm.clear();

    for (int i = 0; i < in.length; i++) {
        hm.put(in[i], i);
    }

    return f(pre, in, 0, in.length - 1, false, null);
}