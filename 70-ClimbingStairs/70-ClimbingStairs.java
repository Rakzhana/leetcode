// Last updated: 29/12/2026, 15:52:34
1class Solution {
2    public int climbStairs(int n) {
3        if (n <= 2) return n;
4        int a = 1, b = 2;
5        for (int i = 3; i <= n; i++) {
6            int c = a + b;
7            a = b;
8            b = c;
9        }
10        return b;
11    }
12}