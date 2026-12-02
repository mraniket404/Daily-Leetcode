
import java.util.*;

class Solution {

    int[] parent;
    int[] size;

    public String smallestStringWithSwaps(
        String s,
        List<List<Integer>> pairs
    ) {

        int n = s.length();

        // Step 1: Initialize DSU
        parent = new int[n];
        size = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
            size[i] = 1;
        }

        // Step 2: Connect indices using Union
        for (List<Integer> pair : pairs) {

            int x = pair.get(0);
            int y = pair.get(1);

            union(x, y);
        }

        // Step 3: Store character frequencies
        int[][] freq = new int[n][26];

        for (int i = 0; i < n; i++) {

            int root = find(i);

            char ch = s.charAt(i);

            freq[root][ch - 'a']++;
        }

        // Step 4: Build the smallest string
        StringBuilder result = new StringBuilder();

        int[] nextChar = new int[n];

        for (int i = 0; i < n; i++) {

            int root = find(i);

            // Find the smallest available character
            for (int j = nextChar[root]; j < 26; j++) {

                if (freq[root][j] > 0) {

                    result.append((char) ('a' + j));

                    freq[root][j]--;

                    nextChar[root] = j;

                    break;
                }
            }
        }

        return result.toString();
    }

    // Find with Path Compression
    private int find(int x) {

        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }

        return parent[x];
    }

    // Union by Size
    private void union(int x, int y) {

        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return;
        }

        if (size[rootX] < size[rootY]) {

            int temp = rootX;
            rootX = rootY;
            rootY = temp;
        }

        parent[rootY] = rootX;

        size[rootX] += size[rootY];
    }
}
