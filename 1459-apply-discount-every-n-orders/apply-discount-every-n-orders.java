import java.util.HashMap;
import java.util.Map;

class Cashier {
    private int n;
    private int discount;
    private int customerCount;
    private Map<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.customerCount = 0;
        this.priceMap = new HashMap<>();
        for (int i = 0; i < products.length; i++) {
            this.priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        this.customerCount++;
        double bill = 0.0;
        for (int i = 0; i < product.length; i++) {
            bill += (double) amount[i] * this.priceMap.get(product[i]);
        }
        if (this.customerCount % this.n == 0) {
            bill = bill * ((100.0 - this.discount) / 100.0);
        }
        return bill;
    }
}
