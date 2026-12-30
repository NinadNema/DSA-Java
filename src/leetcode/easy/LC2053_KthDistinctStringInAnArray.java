package leetcode.easy;

import java.util.ArrayList;
import java.util.HashMap;

public class LC2053_KthDistinctStringInAnArray {
    public static void main(String[] args) {
        LC2053_KthDistinctStringInAnArray lc = new LC2053_KthDistinctStringInAnArray();

        String[] arr = new String[]{"d", "b", "c", "b", "c", "a"};
        int k = 2;

        System.out.println(lc.kthDistinct(arr,k));
    }

    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();

        for(String s : arr){
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        for (String s : arr) {
            if (map.get(s) == 1) {
                k--;

                if (k == 0) {
                    return s;
                }
            }
        }

        return "";
    }
}
