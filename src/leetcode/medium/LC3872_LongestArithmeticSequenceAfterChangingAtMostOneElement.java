package leetcode.medium;

public class LC3872_LongestArithmeticSequenceAfterChangingAtMostOneElement {
    public static void main(String[] args) {
        LC3872_LongestArithmeticSequenceAfterChangingAtMostOneElement lc = new LC3872_LongestArithmeticSequenceAfterChangingAtMostOneElement();

        int[] nums = new int[]{9, 7, 5, 10, 1};

        System.out.println(lc.longestArithmetic(nums));
    }

//  Time Complexity - O(n)
    public int longestArithmetic(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;

        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        right[n - 1] = 1;
        right[n - 2] = 2;

        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        int max = 0;

        for (int x : left) {
            max = Math.max(max, x);
        }

        if (max == n) {
            return n;
        }

        int ans = max + 1;

        for (int i = 1; i < n - 1; i++) {

            int sum = nums[i - 1] + nums[i + 1];

            if (sum % 2 != 0) {
                continue;
            }

            int value = sum / 2;

            boolean leftOk = false;
            boolean rightOk = false;

            if (i > 1) {
                leftOk = nums[i - 2] + value == 2 * nums[i - 1];
            }

            if (i < n - 2) {
                rightOk = nums[i + 2] + value == 2 * nums[i + 1];
            }

            if (leftOk && rightOk) {
                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
            } else if (leftOk) {
                ans = Math.max(ans, left[i - 1] + 2);
            } else if (rightOk) {
                ans = Math.max(ans, right[i + 1] + 2);
            }
        }

        return ans;
    }
}
