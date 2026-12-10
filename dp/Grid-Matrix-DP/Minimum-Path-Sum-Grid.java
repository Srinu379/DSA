public class Main {

    static int f(int i, int j, int[][] arr) {
        int n = arr.length;
        int m = arr[0].length;

        if (i >= n || j >= m) {
            return Integer.MAX_VALUE;
        }

        if (i == n - 1 && j == m - 1) {
            return arr[i][j];
        }

        int right = f(i, j + 1, arr);
        int down = f(i + 1, j, arr);

        if (right != Integer.MAX_VALUE) {
            right += arr[i][j];
        }

        if (down != Integer.MAX_VALUE) {
            down += arr[i][j];
        }

        return Math.min(right, down);
    }

    public static void main(String[] args) {
        int[][] arr = {
            {1, 3, 1},
            {1, 5, 1},
            {4, 2, 1}
        };
        System.out.println(f(0, 0, arr));
    }
}
