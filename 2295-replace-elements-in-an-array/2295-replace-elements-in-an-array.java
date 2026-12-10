import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Solution class for applying sequential element replacement operations on an array
 * of distinct positive integers.
 */
public class Solution {

    /**
     * Replaces elements in {@code nums} according to the given {@code operations}.
     *
     * <p>Algorithm & Approach:
     * Since all elements in {@code nums} are guaranteed to remain distinct after every
     * operation (an existing value is replaced with a value not currently present),
     * we can maintain a reverse-lookup table mapping each current element's value to
     * its index in {@code nums}.
     *
     * <p>For each operation {@code [oldVal, newVal]}:
     * 1. Look up the index {@code idx} of {@code oldVal} in O(1) time.
     * 2. Update {@code nums[idx] = newVal}.
     * 3. Remove {@code oldVal} from the lookup map and insert {@code newVal -> idx}.
     *
     * <p>Time Complexity: O(n + m), where n = nums.length and m = operations.length.
     * Space Complexity: O(n) to store the value-to-index mapping.
     *
     * @param nums       0-indexed array of distinct positive integers
     * @param operations 2D array where each pair [oldVal, newVal] specifies a replacement
     * @return the modified {@code nums} array after all operations are applied
     * @throws IllegalArgumentException if inputs are null or an expected element is missing
     */
    public int[] arrayChange(int[] nums, int[][] operations) {
        if (nums == null || operations == null) {
            throw new IllegalArgumentException("Input arrays must not be null.");
        }

        // Map each value currently in nums to its corresponding 0-based index
        Map<Integer, Integer> valueToIndex = new HashMap<>(nums.length);
        for (int i = 0; i < nums.length; i++) {
            valueToIndex.put(nums[i], i);
        }

        // Process each replacement operation in O(1) average time
        for (int[] op : operations) {
            int oldVal = op[0];
            int newVal = op[1];

            Integer index = valueToIndex.remove(oldVal);
            if (index == null) {
                throw new IllegalArgumentException("Value " + oldVal + " does not exist in nums.");
            }

            // Update the array in-place and record the new value's position
            nums[index] = newVal;
            valueToIndex.put(newVal, index);
        }

        return nums;
    }

    /**
     * Main method with sample test cases to verify the implementation.
     */
    public static void main(String[] args) {
        Solution solution = new Solution();

        // Example 1
        int[] nums1 = {1, 2, 4, 6};
        int[][] ops1 = {{1, 3}, {4, 7}, {6, 1}};
        System.out.println("Example 1 Output: " + Arrays.toString(solution.arrayChange(nums1, ops1)));
        // Expected: [3, 2, 7, 1]

        // Example 2
        int[] nums2 = {1, 2};
        int[][] ops2 = {{1, 3}, {2, 1}, {3, 2}};
        System.out.println("Example 2 Output: " + Arrays.toString(solution.arrayChange(nums2, ops2)));
        // Expected: [2, 1]
    }
}