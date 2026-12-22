
import java.util.*;

class Solution {
    public int minDeletion(String s, int k) {

        int[] freq = new int[26];

        // Step 1: Count frequency
        for (char ch : s.toCharArray()) {
            freq[ch - 'a']++;
        }

        // Step 2: Store frequencies of distinct characters
        List<Integer> list = new ArrayList<>();

        for (int f : freq) {
            if (f > 0) {
                list.add(f);
            }
        }

        // Step 3: Sort frequencies in ascending order
        Collections.sort(list);

        // Step 4: Calculate number of deletions
        int deletions = 0;
        int remove = list.size() - k;

        for (int i = 0; i < remove; i++) {
            deletions += list.get(i);
        }

        return deletions;
    }
}
