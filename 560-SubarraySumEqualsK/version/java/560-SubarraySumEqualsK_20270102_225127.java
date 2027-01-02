// Last updated: 1/2/2027, 10:51:27 PM
1class Solution {
2    public int subarraySum(int[] nums, int k) {
3        int n = nums.length;
4
5        for(int i = 1; i < n; i++){
6            nums[i] += nums[i-1];
7        }
8        int ans = 0;
9        HashMap<Integer, Integer> map = new HashMap<>();
10        map.put(0, 1);
11
12        for(int i = 0; i < n; i++){
13            int val = nums[i] - k;
14            
15            if(map.containsKey(val)){
16                ans += map.get(val);
17            }
18            map.put(nums[i], map.getOrDefault(nums[i], 0) + 1);
19        }
20        return ans;
21    }
22}