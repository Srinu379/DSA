class Solution {

    static int f(int n, int pw, int val, int w,
                 int[] arr, int[] arr2) {

        if (n == -1) {
            if (pw <= w) {
                return val;
            }
            return Integer.MIN_VALUE;
        }

        // Pick
        pw = pw + arr[n];
        val = val + arr2[n];

        int l = Integer.MIN_VALUE;

        if (pw <= w) {
            l = f(n - 1, pw, val, w, arr, arr2);
        }

        // Undo Pick
        pw = pw - arr[n];
        val = val - arr2[n];

        // Skip
        int r = f(n - 1, pw, val, w, arr, arr2);

        return Math.max(l, r);
    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6};       // weights
        int[] arr2 = {5, 11, 13};    // values
        int w = 10;

        System.out.println(
            f(arr.length - 1, 0, 0, w, arr, arr2)
        );
    }
}