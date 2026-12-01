class Solution {

    public int nthUglyNumber(int n, int a, int b, int c) {

        // Calculate LCM
        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmAC = lcm(a, c);
        long lcmABC = lcm(lcmAB, c);

        long low = 1;
        long high = 2000000000L;

        // Binary Search
        while (low < high) {

            long mid = low + (high - low) / 2;

            // Count ugly numbers up to mid
            long count = mid / a + mid / b + mid / c
                       - mid / lcmAB
                       - mid / lcmBC
                       - mid / lcmAC
                       + mid / lcmABC;

            if (count < n) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return (int) low;
    }

    // Calculate GCD
    public long gcd(long a, long b) {

        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    // Calculate LCM
    public long lcm(long a, long b) {

        return (a / gcd(a, b)) * b;
    }
}