class Solution {

    static int f(int n, int t, int v, int c, int[] arr) {

        if (n == -1) {
            if (v == t) {
                return 1;
            }
            return 0;
        }

        // Pick
        v = v + arr[n];

        int l = 0;

        if (v <= t) {
            l = f(n, t, v, c, arr);
        }

        // Undo Pick
        v = v - arr[n];

        // Skip
        int r = f(n - 1, t, v, c, arr);

        return l + r;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        int target = 7;

        System.out.println(f(arr.length - 1, target, 0, 0, arr));
    }
}