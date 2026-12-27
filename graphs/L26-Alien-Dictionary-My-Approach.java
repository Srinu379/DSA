import java.util.*;

class Solution {

    public String alienOrder(String[] s) {

        ArrayList<ArrayList<Integer>> al = new ArrayList<>();
        Queue<Integer> Q = new LinkedList<>();
        HashSet<Integer> hs = new HashSet<>();
        StringBuilder sb = new StringBuilder();

        int[] indegree = new int[26];

        // Initialize adjacency list
        for (int i = 0; i < 26; i++) {
            al.add(new ArrayList<>());
        }

        // Store unique characters
        for (String word : s) {

            for (char ch : word.toCharArray()) {
                hs.add(ch - 'a');
            }
        }

        // Construct graph and calculate indegree
        for (int i = 1; i < s.length; i++) {

            String pre = s[i - 1];
            String cur = s[i];

            int k = 0;

            while (k < pre.length() && k < cur.length()) {

                char ch1 = pre.charAt(k);
                char ch2 = cur.charAt(k);

                if (ch1 != ch2) {

                    al.get(ch1 - 'a').add(ch2 - 'a');

                    indegree[ch2 - 'a'] =
                        indegree[ch2 - 'a'] + 1;

                    break;
                }

                k++;
            }

            // Invalid prefix
            if (k == cur.length() && pre.length() > cur.length()) {
                return "";
            }
        }

        // Insert zero-indegree characters
        for (int i = 0; i < 26; i++) {

            if (indegree[i] == 0 && hs.contains(i)) {
                Q.add(i);
            }
        }

        // Kahn's algorithm
        while (!Q.isEmpty()) {

            int num = Q.poll();

            sb.append((char) (num + 'a'));

            for (int n : al.get(num)) {

                indegree[n] = indegree[n] - 1;

                if (indegree[n] == 0) {
                    Q.add(n);
                }
            }
        }

        // Detect cyclic relationships
        if (sb.length() == hs.size()) {
            return sb.toString();
        } else {
            return "";
        }
    }
}
