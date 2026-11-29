// Last updated: 11/29/2026, 9:00:54 AM
1class Solution {
2    static final long MOD = 1000000007;
3    
4    public int countValidStrings(int n, int k) {
5        long a = power(26, Math.min(n,k));
6        long b = power(25, Math.max(0,n-k));
7        
8        return (int)((a*b) % MOD);
9    }
10     public long power(long a, int b) {
11        long ans = 1;
12
13        while (b > 0) {
14            if (b % 2 == 1) {
15                ans = (ans * a) % MOD;
16            }
17            a = (a * a) % MOD;
18            b /= 2;
19        }
20        return ans;
21    }
22}