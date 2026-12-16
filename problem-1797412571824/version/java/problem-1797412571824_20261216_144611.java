// Last updated: 12/16/2026, 2:46:11 PM
1class Solution {
2    public int longestSubarray(int[] nums) {
3        int n = nums.length;
4        int i = 0, j = 0, prevSubarr = 0;
5        int ans = 1;
6
7        while(j < n){
8            while(j+1 < n && nums[j] <= nums[j+1])
9                j++;
10            int len = j-i+1;
11            ans = Math.max(ans, Math.min(n, len+1));
12
13            boolean cleft = false;
14            boolean cright = false;
15            if(i>1 && i < n-1){
16                cleft = nums[i-2] <= nums[i];
17                cright = nums[i-1] <= nums[i+1];
18            }
19            if(cleft || cright){
20                ans = Math.max(ans, prevSubarr + len);
21            }
22            prevSubarr = len;
23            j++;
24            i = j;
25        }
26        return ans;
27    }
28}