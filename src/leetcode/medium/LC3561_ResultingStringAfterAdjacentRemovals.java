package leetcode.medium;

public class LC3561_ResultingStringAfterAdjacentRemovals {
    public static void main(String[] args) {
        LC3561_ResultingStringAfterAdjacentRemovals lc = new LC3561_ResultingStringAfterAdjacentRemovals();

        String s = "abc";

        System.out.println(lc.resultingString(s));
    }

//  Time Complexity - O(N)
    public String resultingString(String s) {
        StringBuilder stack = new StringBuilder();

        for (char ch : s.toCharArray()) {
            if (!stack.isEmpty() && isConsecutive(stack.charAt(stack.length() - 1), ch)) {
                stack.deleteCharAt(stack.length() - 1);
            } else {
                stack.append(ch);
            }
        }

        return stack.toString();
    }

    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}
