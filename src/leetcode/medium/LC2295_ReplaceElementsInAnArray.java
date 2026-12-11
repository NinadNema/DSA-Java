package leetcode.medium;

import java.util.*;

public class LC2295_ReplaceElementsInAnArray {
    public static void main(String[] args) {
        LC2295_ReplaceElementsInAnArray lc = new LC2295_ReplaceElementsInAnArray();

        int[] nums = new int[]{1, 2};
        int[][] operations = new int[][]{{1, 3}, {2, 1}, {3, 2}};

        System.out.println(Arrays.toString(lc.arrayChange(nums, operations)));
    }

//  Time Complexity - O(n)
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            map.put(nums[i], i);
        }

        for (int[] operation : operations) {
            int oldValue = operation[0];
            int newValue = operation[1];

            int index = map.get(oldValue);

            nums[index] = newValue;

            map.remove(oldValue);
            map.put(newValue, index);
        }

        return nums;
    }
}
