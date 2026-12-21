package leetcode.hard;

public class LC2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings {
    public static void main(String[] args) {
        LC2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings lc = new LC2060_CheckIfAnOriginalStringExistsGivenTwoEncodedStrings();

        String s1 = "internationalization";
        String s2 = "i18n";

        System.out.println(lc.possiblyEquals(s1, s2));
    }

    Boolean[][][] dp;

//  Time Complexity - O(n × m × D)
    public boolean possiblyEquals(String s1, String s2) {
        dp = new Boolean[s1.length() + 1][s2.length() + 1][2001];
        return dfs(s1, s2, 0, 0, 0);
    }

    private boolean dfs(String s1, String s2, int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }

        int index = diff + 1000;

        if (dp[i][j][index] != null) {
            return dp[i][j][index];
        }

        boolean result = false;

        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;

            for (int k = i; k < Math.min(i + 3, s1.length()) && Character.isDigit(s1.charAt(k)); k++) {

                num = num * 10 + (s1.charAt(k) - '0');

                if (dfs(s1, s2, k + 1, j, diff + num)) {
                    return dp[i][j][index] = true;
                }
            }
        }

        if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;

            for (int k = j; k < Math.min(j + 3, s2.length()) && Character.isDigit(s2.charAt(k)); k++) {

                num = num * 10 + (s2.charAt(k) - '0');

                if (dfs(s1, s2, i, k + 1, diff - num)) {
                    return dp[i][j][index] = true;
                }
            }
        }

        if (diff > 0) {
            if (j < s2.length() && Character.isLetter(s2.charAt(j))) {
                result = dfs(s1, s2, i, j + 1, diff - 1);
            }
        } else if (diff < 0) {
            if (i < s1.length() && Character.isLetter(s1.charAt(i))) {
                result = dfs(s1, s2, i + 1, j, diff + 1);
            }
        } else {
            if (i < s1.length() && j < s2.length() && Character.isLetter(s1.charAt(i)) && Character.isLetter(s2.charAt(j)) && s1.charAt(i) == s2.charAt(j)) {
                result = dfs(s1, s2, i + 1, j + 1, 0);
            }
        }

        return dp[i][j][index] = result;
    }
}
