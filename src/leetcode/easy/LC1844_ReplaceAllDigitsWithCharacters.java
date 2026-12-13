package leetcode.easy;

public class LC1844_ReplaceAllDigitsWithCharacters {
    public static void main(String[] args) {
        LC1844_ReplaceAllDigitsWithCharacters lc = new LC1844_ReplaceAllDigitsWithCharacters();

        String s = "a1b2c3d4e";

        System.out.println(lc.replaceDigits(s));
    }

//  Time Complexity - O(n)
    public String replaceDigits(String s) {
        char[] ch = s.toCharArray();

        for (int i = 0; i < ch.length; i++) {
            if(Character.isDigit(ch[i])){
                char c = ch[i - 1];
                int j = ch[i] - '0';
                ch[i] = (char) (c + j);
            }
        }

        StringBuilder sb = new StringBuilder();
        for(char c : ch){
            sb.append(c);
        }

        return sb.toString();
    }
}
