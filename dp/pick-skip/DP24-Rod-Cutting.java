public class RodCutting {

    static int f(int n, int pl, int v, int[] arr, int le) {
        if (n == -1) return v;

        pl = pl + n + 1;
        v = v + arr[n];

        int l = Integer.MIN_VALUE;
        if (pl <= le) {
            l = f(n, pl, v, arr, le);
        }

        pl = pl - (n + 1);
        v = v - arr[n];

        int r = f(n - 1, pl, v, arr, le);

        return Math.max(l, r);
    }

    public static void main(String[] args) {
        int[] arr = {1, 5, 8, 9, 10, 17, 17, 20};
        int L = 8;
        System.out.println(f(arr.length - 1, 0, 0, arr, L)); // 22
    }
}