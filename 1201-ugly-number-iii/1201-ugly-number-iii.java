class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long low = 1, high = 2000000000L;
        long ab = lcm(a, b, high);
        long bc = lcm(b, c, high);
        long ac = lcm(a, c, high);
        long abc = ab > high ? high + 1 : lcm(ab, c, high);
        while (low < high) {
            long mid = low+(high - low)/2;
            long count = mid/a + mid/b + mid/c - mid/ab - mid/bc - mid/ac + mid/abc;

            if (count >= n) high = mid;
            else low = mid + 1;
        }
        return (int) low;
    }
    public long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }
    public long lcm(long a, long b, long limit) {
        long g = gcd(a, b);
        if (a / g > limit / b) return limit + 1;
        return (a / g) * b;
    }
}