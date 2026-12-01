class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        long i = 1;
        long j = 2000000000;
        long res = 0;
        while (i <= j) {
            long mid = i + (j - i) / 2;
            if (CountUgly(mid, a, b, c) >= n) {
                res = mid;
                j = mid - 1;
            } else {
                i = mid + 1;
            }
        }
        return (int) res;

    }

    long CountUgly(long n, long a, long b, long c) {
        long ans = n / a + n / b + n / c
                - n / lcm(a, b)
                - n / lcm(b, c)
                - n / lcm(a, c)
                + n / lcm(lcm(a, b), c);
        return ans;

    }

    long lcm(long a, long b) {
        return (a / gcd(a, b)) * b;
    }

    long gcd(long a, long b) {
        while (b != 0) {
            long temp = b;
            b = a % b;
            a = temp;
        }
        return a;
    }

}