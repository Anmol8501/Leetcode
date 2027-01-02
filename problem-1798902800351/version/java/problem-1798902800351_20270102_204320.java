// Last updated: 1/2/2027, 8:43:20 PM
1class Solution {
2    public int maximumPowerValue(int n) {
3        if (n <= 1) return n;
4
5        int l = 1, r = n;
6
7        while (l < r) {
8            int x = l + (r - l) / 2;
9
10            double a = (n - x) * Math.log(x);
11            double b = (n - x - 1) * Math.log(x + 1);
12
13            if (a < b) {
14                l = x + 1;
15            } else {
16                r = x;
17            }
18        }
19
20        return (int) power(l, n - l);
21    }
22    private long power(int x, int y){
23        long m = 1000000007L;
24        long a = x % m, b = 1;
25
26        while (y > 0) {
27            if ((y & 1) == 1) {
28                b = (b * a) % m;
29            }
30            a = (a * a) % m;
31            y >>= 1;
32        }
33
34        return b;
35    }
36}