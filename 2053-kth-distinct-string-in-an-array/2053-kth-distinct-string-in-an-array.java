
import java.util.HashMap;

class Solution {
    public String kthDistinct(String[] arr, int k) {

        // Step 1: Count frequency of every string
        HashMap<String, Integer> map = new HashMap<>();

        for (String str : arr) {
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        // Step 2: Find the kth distinct string
        for (String str : arr) {

            // Check if string appears exactly once
            if (map.get(str) == 1) {

                k--;

                // Return when kth distinct string is found
                if (k == 0) {
                    return str;
                }
            }
        }

        // Fewer than k distinct strings
        return "";
    }
}
