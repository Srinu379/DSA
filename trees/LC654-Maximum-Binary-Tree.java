class Solution {

    int findmax(int[] arr, int min, int max) {

        int maxi = arr[min];
        int index = min;

        for (int i = min; i <= max; i++) {

            if (maxi < arr[i]) {

                maxi = arr[i];
                index = i;
            }
        }

        return index;
    }

    TreeNode f(int[] arr, int min, int max) {

        if (min == max) {

            TreeNode node = new TreeNode(arr[min]);

            node.left = null;
            node.right = null;

            return node;
        }

        if (min > max)
            return null;

        int maxi = findmax(arr, min, max);

        TreeNode node = new TreeNode(arr[maxi]);

        node.left = f(arr, min, maxi - 1);

        node.right = f(arr, maxi + 1, max);

        return node;
    }

    public TreeNode constructMaximumBinaryTree(int[] nums) {

        return f(nums, 0, nums.length - 1);
    }
}