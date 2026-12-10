public class Main {

    static int f(int i, int j, int[][] triangle) {
        int n = triangle.length;

        // Base case: reached the last row
        if (i == n - 1) {
            return triangle[i][j];
        }

        // Move down
        int down = f(i + 1, j, triangle);

        // Move diagonally down-right
        int diagonal = f(i + 1, j + 1, triangle);

        // Current cell + minimum of both paths
        return triangle[i][j] + Math.min(down, diagonal);
    }

    public static void main(String[] args) {
        int[][] triangle = {
            {2},
            {3, 4},
            {6, 5, 7},
            {4, 1, 8, 3}
        };

        System.out.println(f(0, 0, triangle));
    }
}
