package leetcode.easy;

public class LC1961_CheckIfStringIsAPrefixOfArray {
    public static void main(String[] args) {
        LC1961_CheckIfStringIsAPrefixOfArray lc = new LC1961_CheckIfStringIsAPrefixOfArray();


        String s = "iloveleetcode";
        String[] words = new String[]{"i", "love", "leetcode", "apples"};

        System.out.println(lc.isPrefixString(s, words));
    }


//  Time Complexity - O(n × |s|)
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();

        for (String word : words) {
            sb.append(word);

            if (sb.length() > s.length()) {
                return false;
            }

            if (sb.toString().equals(s)) {
                return true;
            }
        }

        return false;
    }
}
