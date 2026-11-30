package leetcode.medium;

public class LC1357_ApplyDiscountEveryNOrders {
    public static void main(String[] args) {

        int n = 3;
        int discount = 50;
        int[] products = {1, 2, 3, 4, 5, 6, 7};
        int[] prices = {100, 200, 300, 400, 300, 200, 100};

        LC1357_ApplyDiscountEveryNOrders lc = new LC1357_ApplyDiscountEveryNOrders(n, discount, products, prices);

        System.out.println(lc.getBill(new int[]{1, 2}, new int[]{1, 2}));

        System.out.println(lc.getBill(new int[]{3, 7}, new int[]{10, 10}));

        System.out.println(lc.getBill(new int[]{1, 2, 3, 4, 5, 6, 7}, new int[]{1, 1, 1, 1, 1, 1, 1}));

        System.out.println(lc.getBill(new int[]{4}, new int[]{10}));

        System.out.println(lc.getBill(new int[]{7, 3}, new int[]{10, 10}));

        System.out.println(lc.getBill(new int[]{7, 5, 3, 1, 6, 4, 2}, new int[]{10, 10, 10, 9, 9, 9, 7}));

        System.out.println(lc.getBill(new int[]{2, 3, 5}, new int[]{5, 3, 2}));
    }

    int n;
    int discount;
    int count;
    int[] prices;

    public LC1357_ApplyDiscountEveryNOrders(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.prices = new int[201];

        for (int i = 0; i < products.length; i++) {
            this.prices[products[i]] = prices[i];
        }
    }

//  Time Complexity - O(k)
    public double getBill(int[] product, int[] amount) {
        count++;

        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += prices[product[i]] * amount[i];
        }

        if (count % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}