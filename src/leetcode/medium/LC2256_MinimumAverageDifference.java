package leetcode.medium;

public class LC2256_MinimumAverageDifference {
    public static void main(String[] args) {
        LC2256_MinimumAverageDifference lc = new LC2256_MinimumAverageDifference();

        int[] nums = new int[]{2, 5, 3, 9, 5, 3};

        System.out.println(lc.minimumAverageDifference(nums));
    }

//  Method 1: Total Sum + Prefix sum
//  Time Complexity - O(n)
    public int minimumAverageDifference(int[] nums) {
        long total = 0;

        for (int num : nums) {
            total += num;
        }

        long min = Long.MAX_VALUE;
        int ans = 0;
        long leftSum = 0;

        for (int i = 0; i < nums.length; i++) {
            leftSum += nums[i];

            long leftAvg = leftSum / (i + 1);

            long rightSum = total - leftSum;

            long rightAvg = 0;

            if (i != nums.length - 1) {
                rightAvg = rightSum / (nums.length - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }


//  Method 2: Brute Force
//  Time Complexity - O(n^2)

    public int minimumAverageDifference1(int[] nums) {
        int min = Integer.MAX_VALUE;
        int ans = 0;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;

            for (int j = 0; j < i + 1; j++) {
                sum += nums[j];
            }

            int sum1 = 0;

            for (int j = i + 1; j < nums.length; j++) {
                sum1 += nums[j];
            }

            int avg1 = (sum / (i + 1));
            int avg2 = 0;

            if (i + 1 < nums.length) {
                avg2 = sum1 / (nums.length - (i + 1));
            }

            int avg = Math.abs(avg1 - avg2);

            if (avg < min) {
                min = avg;
                ans = i;
            }
        }

        return ans;
    }
}
