package leetcode.hard;

public class LC2301_MatchSubstringAfterReplacement {
    public static void main(String[] args) {
        LC2301_MatchSubstringAfterReplacement lc = new LC2301_MatchSubstringAfterReplacement();

        String s = "fool3e7bar";
        String sub = "leet";
        char[][] mappings = new char[][]{{'e', '3'}, {'t', '7'}, {'t', '8'}};

        System.out.println(lc.matchReplacement(s, sub, mappings));
    }

//  Time Complexity - O((n − k + 1) · k)
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] can = new boolean[128][128];
        for (char[] m : mappings) {
            can[m[0]][m[1]] = true;
        }
        int n = s.length();
        int k = sub.length();
        for (int i = 0; i + k <= n; i++) {
            boolean ok = true;
            for (int j = 0; j < k; j++) {
                char a = sub.charAt(j);
                char b = s.charAt(i + j);
                if (a != b && !can[a][b]) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                return true;
            }
        }
        return false;
    }
}
