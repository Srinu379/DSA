class Solution {
    public int findTargetSumWays(int[] arr, int target) {
        return f(arr.length - 1, 0, target, arr);
    }

    static int f(int n, int sum, int target, int[] arr) {
        if (n == -1) {
            if (sum == target) return 1;
            return 0;
        }

        int plus = f(n - 1, sum + arr[n], target, arr);
        int minus = f(n - 1, sum - arr[n], target, arr);

        return plus + minus;
    }
}