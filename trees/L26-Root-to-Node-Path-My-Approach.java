import java.util.*;

class Solution {

    ArrayList<Integer> al = new ArrayList<>();

    boolean f(Node node, int t)
    {
        if (node == null)
            return false;

        al.add(node.data);

        if (node.data == t)
            return true;

        boolean l = f(node.left, t);

        if (l)
            return true;

        boolean r = f(node.right, t);

        if (r)
            return true;

        al.remove(al.size() - 1);

        return false;
    }
}