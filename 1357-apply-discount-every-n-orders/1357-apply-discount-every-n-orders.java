
import java.util.*;

class Cashier {

    private int n;
    private int discount;
    private int customerCount;

    private HashMap<Integer, Integer> priceMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {

        this.n = n;
        this.discount = discount;
        this.customerCount = 0;

        // Store product ID and price
        priceMap = new HashMap<>();

        for (int i = 0; i < products.length; i++) {
            priceMap.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {

        // Count current customer
        customerCount++;

        double bill = 0;

        // Calculate subtotal
        for (int i = 0; i < product.length; i++) {

            int id = product[i];
            int quantity = amount[i];

            int price = priceMap.get(id);

            bill += (double) price * quantity;
        }

        // Apply discount to every nth customer
        if (customerCount % n == 0) {

            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}
