package leetcode.medium;

public class LC1201_UglyNumberIII {
    public static void main(String[] args) {
        LC1201_UglyNumberIII lc = new LC1201_UglyNumberIII();

        int n = 4;
        int a = 2;
        int b = 3;
        int c = 4;

        System.out.println(lc.nthUglyNumber(n, a, b, c));
    }

//  Time Complexity - O(log(2 × 10⁹))
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1;
        long high = 2_000_000_000L;

        long ab = lcm(a, b);
        long ac = lcm(a, c);
        long bc = lcm(b, c);
        long abc = lcm(ab, c);

        while (low < high) {
            long mid = low + (high - low) / 2;

            long count = mid / a + mid / b + mid / c - mid / ab - mid / ac - mid / bc + mid / abc;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }
}
