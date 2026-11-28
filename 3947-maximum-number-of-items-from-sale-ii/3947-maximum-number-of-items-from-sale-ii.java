
import java.util.*;

class Solution {

    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        // Step 1: Count frequency of each factor
        int[] freq = new int[n + 1];

        for (int i = 0; i < n; i++) {
            freq[items[i][0]]++;
        }

        // Step 2: Count items whose factors are multiples
        int[] multipleCount = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            for (int j = i; j <= n; j += i) {
                multipleCount[i] += freq[j];
            }
        }

        // Step 3: Find minimum price
        int minPrice = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            minPrice = Math.min(minPrice, items[i][1]);
        }

        // Step 4: Sort item indices by price
        Integer[] order = new Integer[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) ->
            Integer.compare(items[a][1], items[b][1])
        );

        // Step 5: Purchase bonus-eligible copies
        long remaining = budget;
        long answer = 0;

        for (int idx : order) {

            int factor = items[idx][0];
            int price = items[idx][1];

            // Number of possible free copies
            int freeCount = multipleCount[factor] - 1;

            // No additional free copies available
            if (freeCount == 0) {
                continue;
            }

            // Bonus purchase is not beneficial
            if (price >= 2L * minPrice) {
                break;
            }

            // Maximum copies we can purchase
            long canBuy = Math.min(
                (long) freeCount,
                remaining / price
            );

            // Each such purchase gives 2 total copies
            answer += 2L * canBuy;

            remaining -= canBuy * price;

            // Cannot afford the next item
            if (canBuy < freeCount) {
                break;
            }
        }

        // Step 6: Buy normal copies using remaining budget
        answer += remaining / minPrice;

        return (int) answer;
    }
}
