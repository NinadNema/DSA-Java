package leetcode.medium;

public class LC2086_MinimumNumberOfFoodBucketsToFeedTheHamsters {
    public static void main(String[] args) {
        LC2086_MinimumNumberOfFoodBucketsToFeedTheHamsters lc = new LC2086_MinimumNumberOfFoodBucketsToFeedTheHamsters();

        String hamsters = "H..H";

        System.out.println(lc.minimumBuckets(hamsters));
    }

//  Time Complexity - O(n)
    public int minimumBuckets(String hamsters) {
        char[] s = hamsters.toCharArray();
        int n = s.length;
        int count = 0;
        for (int i = 0; i < n; i++) {
            if (s[i] != 'H') {
                continue;
            }
            if (i > 0 && s[i - 1] == 'B') {
                continue;
            }
            if (i + 1 < n && s[i + 1] == '.') {
                s[i + 1] = 'B';
                count++;
            } else if (i > 0 && s[i - 1] == '.') {
                s[i - 1] = 'B';
                count++;
            } else {
                return -1;
            }
        }
        return count;
    }
}
