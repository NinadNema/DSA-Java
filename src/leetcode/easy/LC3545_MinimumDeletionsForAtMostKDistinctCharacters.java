package leetcode.easy;

import java.util.Arrays;

public class LC3545_MinimumDeletionsForAtMostKDistinctCharacters {
    public static void main(String[] args) {
        LC3545_MinimumDeletionsForAtMostKDistinctCharacters lc = new LC3545_MinimumDeletionsForAtMostKDistinctCharacters();

        String s = "abc";
        int k = 2;

        System.out.println(lc.minDeletion(s, k));
    }

    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) distinct++;
        }

        if (distinct <= k) return 0;

        Arrays.sort(freq);

        int deletions = 0;
        int remove = distinct - k;

        for (int i = 0; i < 26 && remove > 0; i++) {
            if (freq[i] > 0) {
                deletions += freq[i];
                remove--;
            }
        }

        return deletions;
    }
}
