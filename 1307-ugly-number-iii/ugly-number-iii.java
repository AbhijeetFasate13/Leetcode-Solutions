
class Solution {

    private long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

    private long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    private long numberOfNumbersLessThanKDivisibleBy(
            long k, long a, long b, long c) {

        long ab = lcm(a, b);
        long bc = lcm(b, c);
        long ca = lcm(c, a);
        long abc = lcm(ab, c);

        return k / a + k / b + k / c
                - k / ab - k / bc - k / ca
                + k / abc;
    }

    public int nthUglyNumber(int n, int a, int b, int c) {

        long left = 0;
        long right = (long) n * Math.min(a, Math.min(b, c));

        while (left + 1 < right) {

            long mid = left + (right - left) / 2;

            if (numberOfNumbersLessThanKDivisibleBy(
                    mid, a, b, c) >= n) {
                right = mid;
            } else {
                left = mid;
            }
        }

        return (int) right;
    }
}
