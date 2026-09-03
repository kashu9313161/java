// package keshav.leetcode;

// https://leetcode.com/problems/sqrtx/

class Sqrt {
    public int mySqrt(int x) {
        if (x < 2) return x;  // for 0 and 1

        int s = 0;
        int e = x;
        int ans = 0;

        while (s <= e) {
            int m = s + (e - s) / 2;

            if ((long) m * m == x) {
                return m;
            }

            if ((long) m * m < x) {
                ans = m;       // possible floor of sqrt
                s = m + 1;
            } else {
                e = m - 1;
            }
        }
        return ans;
    }
}
