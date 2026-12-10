static int f(int n, int t, int s, int[] arr) {
    if (n == -1) {
        if (s == t) return 1;
        return 0;
    }

    int s1 = s + arr[n];
    int l = f(n - 1, t, s1, arr);

    int s2 = s - arr[n];
    int r = f(n - 1, t, s2, arr);

    return l + r;
}