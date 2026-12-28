import java.util.*;

class Solution {

    public int ladderLength(String beginWord, String endWord,
                            List<String> wordList) {

        String[] words = wordList.toArray(new String[0]);

        ArrayList<ArrayList<Integer>> al = new ArrayList<>();
        Queue<Integer> Q = new LinkedList<>();

        int[] dis = new int[words.length + 1];
        Arrays.fill(dis, Integer.MAX_VALUE);

        // Initialize adjacency list
        for (int i = 0; i <= words.length; i++) {

            al.add(new ArrayList<>());
        }

        // Construct graph
        for (int i = 0; i < words.length; i++) {

            String str1 = words[i];

            for (int j = 0; j < words.length; j++) {

                if (i != j) {

                    String str2 = words[j];

                    int i1 = 0;
                    int j1 = 0;
                    int count = 0;

                    while (i1 < str1.length() &&
                           j1 < str2.length()) {

                        if (str1.charAt(i1) != str2.charAt(j1)) {
                            count++;
                        }

                        i1++;
                        j1++;
                    }

                    if (count == 1) {
                        al.get(i + 1).add(j + 1);
                    }
                }
            }
        }

        // Connect beginWord
        String str1 = beginWord;

        for (int j = 0; j < words.length; j++) {

            String str2 = words[j];

            int i1 = 0;
            int j1 = 0;
            int count = 0;

            while (i1 < str1.length() &&
                   j1 < str2.length()) {

                if (str1.charAt(i1) != str2.charAt(j1)) {
                    count++;
                }

                i1++;
                j1++;
            }

            if (count == 1) {
                al.get(0).add(j + 1);
                al.get(j + 1).add(0);
            }
        }

        // BFS
        dis[0] = 0;
        Q.add(0);

        while (!Q.isEmpty()) {

            int num = Q.poll();

            for (int num1 : al.get(num)) {

                if (dis[num1] > dis[num] + 1) {

                    dis[num1] = dis[num] + 1;

                    Q.add(num1);
                }
            }
        }

        // Find endWord index
        for (int ind = 0; ind < words.length; ind++) {

            if (words[ind].equals(endWord)) {

                if (dis[ind + 1] == Integer.MAX_VALUE) {
                    return 0;
                }

                return dis[ind + 1] + 1;
            }
        }

        return 0;
    }
}
