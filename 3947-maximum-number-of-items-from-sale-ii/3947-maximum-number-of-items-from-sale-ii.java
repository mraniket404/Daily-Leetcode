
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        // Step 1: Find maximum factor and minimum price
        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Step 2: Count frequency of each factor
        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Step 3: Calculate free item count for each factor
        int[] gain = new int[maxFactor + 1];

        for (int f = 1; f <= maxFactor; f++) {

            int count = 0;

            for (int multiple = f;
                 multiple <= maxFactor;
                 multiple += f) {

                count += freq[multiple];
            }

            gain[f] = count - 1;
        }

        // Step 4: Store profitable bonus purchases by price
        TreeMap<Long, Long> bonus = new TreeMap<>();

        for (int[] item : items) {

            int factor = item[0];
            long price = item[1];

            if (price >= 2 * minPrice) {
                continue;
            }

            int available = gain[factor];

            if (available > 0) {
                bonus.merge(price, (long) available, Long::sum);
            }
        }

        // Step 5: Purchase bonus copies from cheapest to expensive
        long remainingBudget = budget;
        long answer = 0;

        for (Map.Entry<Long, Long> entry : bonus.entrySet()) {

            long price = entry.getKey();
            long available = entry.getValue();

            long take = Math.min(
                available,
                remainingBudget / price
            );

            answer += take * 2;
            remainingBudget -= take * price;
        }

        // Step 6: Purchase normal copies with remaining budget
        answer += remainingBudget / minPrice;

        return (int) answer;
    }
}
