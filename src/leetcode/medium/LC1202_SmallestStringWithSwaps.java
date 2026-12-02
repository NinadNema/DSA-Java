package leetcode.medium;

import java.util.*;

public class LC1202_SmallestStringWithSwaps {
    public static void main(String[] args) {
        LC1202_SmallestStringWithSwaps lc = new LC1202_SmallestStringWithSwaps();

        String s = "dcab";
        java.util.List<java.util.List<Integer>> pairs = new java.util.ArrayList<>(java.util.Arrays.asList(new java.util.ArrayList<Integer>(java.util.Arrays.asList(0, 3)), new java.util.ArrayList<Integer>(java.util.Arrays.asList(1, 2))));

        System.out.println(lc.smallestStringWithSwaps(s, pairs));
    }

    int[] parent;

//  Time Complexity - O((n + p) α(n) + n log n)
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        Map<Integer, PriorityQueue<Character>> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            map.computeIfAbsent(root, k -> new PriorityQueue<>())
                    .offer(s.charAt(i));
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n; i++) {
            int root = find(i);
            ans.append(map.get(root).poll());
        }

        return ans.toString();
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    private void union(int a, int b) {
        int rootA = find(a);
        int rootB = find(b);

        if (rootA != rootB) {
            parent[rootB] = rootA;
        }
    }
}
