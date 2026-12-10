import java.util.*;

public class Main {
    static int[] arr = {1, 2, 1};
    static int k = 2;
    static int s = 0;

    static ArrayList<Integer> list = new ArrayList<>();

    static void f(int i, int sum) {
        // Base case
        if (i == arr.length) {
            if (sum == k) {
                System.out.println(list);
                s = 1;
            }
            return;
        }

        // PICK
        if (s == 0) {
            list.add(arr[i]);
            f(i + 1, sum + arr[i]);
        }

        // BACKTRACK
        if (s == 0) {
            list.remove(list.size() - 1);

            // SKIP
            f(i + 1, sum);
        }
    }

    public static void main(String[] args) {
        f(0, 0);
    }
}
