import java.util.Arrays;

public class Solution {

    /**
     * Determines if string `s` can become a subsequence of string `t`
     * by replacing at most one character in `s`.
     *
     * Approach: Prefix & Suffix Greedy Matching
     * - If we replace the character at index `i` in `s`, then:
     *   1. The prefix `s[0 ... i-1]` must be a subsequence of some prefix `t[0 ... p-1]`.
     *   2. The suffix `s[i+1 ... n-1]` must be a subsequence of some suffix `t[q+1 ... m-1]`.
     *   3. There must be at least one character strictly between index `p` and index `q` in `t`
     *      (i.e., `p < q` when `p` is the index of the last matched char of prefix and `q` is
     *      the index of the first matched char of suffix) to match the replaced `s[i]`.
     *
     * Time Complexity: O(|s| + |t|)
     * Space Complexity: O(|s|)
     *
     * @param s The source string to modify and match as a subsequence
     * @param t The target string
     * @return true if `s` can be a subsequence of `t` with at most one replacement, false otherwise
     */
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        // If `s` is longer than `t`, it can never be a subsequence of `t`
        if (n > m) {
            return false;
        }

        // prefixMatch[i] stores the earliest index in `t` where `s[i]` is matched
        // when greedily matching `s` from left to right.
        int[] prefixMatch = new int[n];
        Arrays.fill(prefixMatch, m); // Default to `m` (out of bounds) if unmatchable

        int tIdx = 0;
        for (int sIdx = 0; sIdx < n; sIdx++) {
            while (tIdx < m && t.charAt(tIdx) != s.charAt(sIdx)) {
                tIdx++;
            }
            if (tIdx < m) {
                prefixMatch[sIdx] = tIdx;
                tIdx++; // Move past the matched character in `t`
            } else {
                break; // No further characters in `s` can be matched from the left
            }
        }

        // Case 0 replacements: If the entire string `s` matched `t` already
        if (prefixMatch[n - 1] < m) {
            return true;
        }

        // suffixMatch[i] stores the latest index in `t` where `s[i]` is matched
        // when greedily matching `s` from right to left.
        int[] suffixMatch = new int[n];
        Arrays.fill(suffixMatch, -1); // Default to `-1` (out of bounds) if unmatchable

        tIdx = m - 1;
        for (int sIdx = n - 1; sIdx >= 0; sIdx--) {
            while (tIdx >= 0 && t.charAt(tIdx) != s.charAt(sIdx)) {
                tIdx--;
            }
            if (tIdx >= 0) {
                suffixMatch[sIdx] = tIdx;
                tIdx--; // Move before the matched character in `t`
            } else {
                break; // No further characters in `s` can be matched from the right
            }
        }

        // Try replacing each index `i` in `s` (0 <= i < n)
        for (int i = 0; i < n; i++) {
            // Earliest index in `t` used by `s[0 ... i-1]` (-1 if i == 0)
            int leftBoundInT = (i == 0) ? -1 : prefixMatch[i - 1];

            // Latest index in `t` used by `s[i+1 ... n-1]` (m if i == n - 1)
            int rightBoundInT = (i == n - 1) ? m : suffixMatch[i + 1];

            // Both prefix and suffix must be valid subsequences, and there must be
            // at least one index in `t` strictly between `leftBoundInT` and `rightBoundInT`
            // (i.e., `rightBoundInT - leftBoundInT >= 2`) to match the replaced `s[i]`.
            if (leftBoundInT < m && rightBoundInT >= 0 && (rightBoundInT - leftBoundInT >= 2)) {
                return true;
            }
        }

        return false;
    }

    // Main method with test cases to verify the solution
    public static void main(String[] args) {
        Solution solver = new Solution();

        // Example 1: Expected true ("cat" -> "cht" in "chat")
        System.out.println("Example 1: " + solver.canMakeSubsequence("cat", "chat"));

        // Example 2: Expected false ("plane" in "apple")
        System.out.println("Example 2: " + solver.canMakeSubsequence("plane", "apple"));

        // Edge Case 1: Single character strings (Expected true)
        System.out.println("Edge Case 1: " + solver.canMakeSubsequence("a", "z"));

        // Edge Case 2: Already a valid subsequence with 0 replacements (Expected true)
        System.out.println("Edge Case 2: " + solver.canMakeSubsequence("ace", "abcde"));

        // Edge Case 3: Replacement needed at the end of `s` (Expected true)
        System.out.println("Edge Case 3: " + solver.canMakeSubsequence("abz", "abc"));
    }
}