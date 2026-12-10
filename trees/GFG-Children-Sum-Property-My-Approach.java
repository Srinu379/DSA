class Solution {

    int f(Node node)
    {
        if(node == null)
            return 0;

        int total = 0;

        if(node.left != null)
            total = total + node.left.data;

        if(node.right != null)
            total = total + node.right.data;

        if(node.data > total)
        {
            if(node.left != null)
            {
                node.left.data = node.data;
            }

            if(node.right != null)
            {
                node.right.data = node.data;
            }

        }
        else
        {
            node.data = total;
        }

        int l = f(node.left);
        int r = f(node.right);

        if(node.left != null || node.right != null)
        {
            node.data = l + r;
        }

        return node.data;

    }
}