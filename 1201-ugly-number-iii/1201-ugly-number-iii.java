
class Solution {

    public int nthUglyNumber(int n, int a, int b, int c) {

        long low = 1;
        long high = 2_000_000_000L;

        // Calculate LCM of pairs
        long lcmAB = lcm(a, b);
        long lcmBC = lcm(b, c);
        long lcmAC = lcm(a, c);

        // Calculate LCM of all three
        long lcmABC = lcm(lcmAB, c);

        // Binary Search
        while (low < high) {

            long mid = low + (high - low) / 2;

            // Count ugly numbers from 1 to mid
            long count = mid / a
                       + mid / b
                       + mid / c
                       - mid / lcmAB
                       - mid / lcmBC
                       - mid / lcmAC
                       + mid / lcmABC;

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return (int) low;
    }

    // GCD using Euclidean Algorithm
    private long gcd(long a, long b) {

        while (b != 0) {

            long temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }

    // LCM calculation
    private long lcm(long a, long b) {

        return (a / gcd(a, b)) * b;
    }
}
