class Solution {

    int i = 0;

    boolean f(String str) {

        if (i >= str.length()) {
            return false;
        }

        if (str.charAt(i) == '#') {
            while (i < str.length() && str.charAt(i) != ',') {
                i++;
            }

            i++;
            return true;
        }

        while (i < str.length() && str.charAt(i) != ',') {
            i++;
        }

        i++;

        boolean l = f(str);

        if (!l) {
            return false;
        }

        boolean r = f(str);

        if (!r) {
            return false;
        }

        return true;
    }

    public boolean isValidSerialization(String preorder) {

        i = 0;

        boolean result = f(preorder);

        if (i < preorder.length()) {
            result = false;
        }

        return result;
    }
}