import java.util.*;

public class Main {
    static int[] arr = {1, 2, 3, 4};
    static int m = arr.length;
    static int[] t = new int[m];
    static ArrayList<Integer> l = new ArrayList<>();

    static void f(int n) {
        if (n == 0) {
            System.out.println(l);
            return;
        }

        for (int i = 0; i < m; i++) {
            if (t[i] != 1) {
                l.add(arr[i]);
                t[i] = 1;

                f(n - 1);

                l.remove(l.size() - 1);
                t[i] = 0;
            }
        }
    }

    public static void main(String[] args) {
        f(arr.length);
    }
}
