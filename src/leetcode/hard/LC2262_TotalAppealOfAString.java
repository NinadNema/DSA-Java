package leetcode.hard;

import java.util.Arrays;

public class LC2262_TotalAppealOfAString {
    public static void main(String[] args) {
        LC2262_TotalAppealOfAString lc = new LC2262_TotalAppealOfAString();

        String s = "abbca";

        System.out.println(lc.appealSum(s));
    }

//  Time Complexity - O(n)
    public long appealSum(String s) {
        int n = s.length();
        int[] last = new int[26];

        Arrays.fill(last, -1);

        long ans = 0;

        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';

            ans += (long) (i - last[ch]) * (n - i);

            last[ch] = i;
        }

        return ans;
    }
}
