class Solution {

    boolean f(int n, int t, int sum, int[] arr) {
        if (n == -1) {
            if (sum == t)
                return true;
            return false;
        }

        // Pick arr[n]
        sum = sum + arr[n];

        if (f(n - 1, t, sum, arr) == true)
            return true;

        // Undo the pick
        sum = sum - arr[n];

        // Skip arr[n]
        if (f(n - 1, t, sum, arr) == true)
            return true;

        return false;
    }

    public boolean canPartition(int[] nums) {
        int total = 0;

        for (int x : nums) {
            total += x;
        }

        // Odd total cannot be divided into two equal subsets
        if (total % 2 != 0)
            return false;

        int target = total / 2;

        return f(nums.length - 1, target, 0, nums);
    }
}
