package leetcode.easy;

public class LC3884_FirstMatchingCharacterFromBothEnds {
    public static void main(String[] args) {
        LC3884_FirstMatchingCharacterFromBothEnds lc = new LC3884_FirstMatchingCharacterFromBothEnds();

        String s = "abcacbd";

        System.out.println(lc.firstMatchingIndex(s));
    }

//  Time Complexity - O(n)
    public int firstMatchingIndex(String s) {
        char[] ch = s.toCharArray();

        int n = ch.length;
        for (int i = 0; i < n; i++) {
            if(ch[i] == ch[n - i - 1]){
                return i;
            }
        }

        return -1;
    }
}
