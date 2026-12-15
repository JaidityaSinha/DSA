package Arrays;

import java.util.HashMap;

public class ApplyDiscountEveryNOrders {
    static class Cashier {
        int customer = 0;
        int n;
        int discount;
        HashMap<Integer, Integer> map;
        public Cashier(int n, int discount, int[] products, int[] prices) {
            this.n = n;
            this.discount = discount;
            map = new HashMap<>();

            for (int i = 0; i < products.length; i++)
                map.put(products[i], prices[i]);
        }

        public double getBill(int[] product, int[] amount) {
            customer++;
            boolean discountApply = false;

            if (customer % n == 0)
                discountApply = true;

            long preDisBill = 0;

            for (int i = 0; i < product.length; i++)
                preDisBill += (long) map.get(product[i]) * amount[i];

            if (discountApply)
                return preDisBill * ((100 - discount) / 100.0);
            else
                return preDisBill;
        }
    }
}
