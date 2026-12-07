
class Solution {
    public int minimumBuckets(String hamsters) {

        char[] arr = hamsters.toCharArray();
        int count = 0;
        int n = arr.length;

        for (int i = 0; i < n; i++) {

            // Process only hamster positions
            if (arr[i] != 'H') {
                continue;
            }

            // Already fed by a bucket on the left
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }

            // Prefer placing a bucket on the right
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                count++;
            }

            // Otherwise, place a bucket on the left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                count++;
            }

            // Cannot feed this hamster
            else {
                return -1;
            }
        }

        return count;
    }
}
