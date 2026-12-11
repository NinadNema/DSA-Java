package leetcode.medium;

public class LC3983_SubsequenceAfterOneReplacement {
    public static void main(String[] args) {
        LC3983_SubsequenceAfterOneReplacement lc = new LC3983_SubsequenceAfterOneReplacement();

        String s = "cat";
        String t = "chat";

        System.out.println(lc.canMakeSubsequence(s, t));
    }

//  Time Complexity - O(n)
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();

        int zero = 0;
        int one = 0;

        for (char ch : t.toCharArray()) {
            int oldZero = zero;
            int oldOne = one;

            if (zero < n && s.charAt(zero) == ch) {
                zero++;
            }

            if (one < n && s.charAt(one) == ch) {
                one++;
            }

            if (oldZero < n) {
                one = Math.max(one, oldZero + 1);
            }
        }

        return one == n;
    }
}
