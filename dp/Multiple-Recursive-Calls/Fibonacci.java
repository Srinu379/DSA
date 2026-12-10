public class Main {

    static int f(int n) {
        // Base case
        if (n <= 1) {
            return n;
        }

        // Two recursive calls
        int left = f(n - 1);
        int right = f(n - 2);

        return left + right;
    }

    public static void main(String[] args) {
        System.out.println(f(6));
    }
}
