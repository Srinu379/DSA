int j = 0;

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

    int index = search(pre[j], in, min, max);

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

int search(int val, int[] in, int min, int max) {

    int found = -1;

    for (int i = min; i <= max; i++) {
        if (in[i] == val) {
            found = i;
            break;
        }
    }

    return found;
}