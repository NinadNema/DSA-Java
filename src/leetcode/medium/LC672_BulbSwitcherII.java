package leetcode.medium;

public class LC672_BulbSwitcherII {
    public static void main(String[] args) {
        LC672_BulbSwitcherII lc = new LC672_BulbSwitcherII();

        int n = 1;
        int presses = 1;

        System.out.println(lc.flipLights(n, presses));
    }

//  Time Complexity - O(1)
    public int flipLights(int n, int presses) {
        if (presses == 0) return 1;

        if (n == 1) return 2;

        if (n == 2) {
            if (presses == 1) return 3;
            return 4;
        }

        if (presses == 1) return 4;
        if (presses == 2) return 7;

        return 8;
    }
}
