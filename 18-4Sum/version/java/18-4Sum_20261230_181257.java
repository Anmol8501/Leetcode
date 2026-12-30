// Last updated: 12/30/2026, 6:12:57 PM
1class Solution {
2    public List<List<Integer>> fourSum(int[] nums, int target) {
3        List<List<Integer>> list = new ArrayList<>();
4        int n = nums.length; 
5        Arrays.sort(nums);
6        
7        for(int i = 0; i < n; i++){
8            if(i > 0 && nums[i] == nums[i-1]) continue;
9            for(int j = i+1; j < n; ){
10                int p = j + 1, q = n - 1;
11
12                while(p < q){
13                    long sum = (long)nums[i]+nums[j]+nums[p]+nums[q];
14                    if(sum < target) p++;
15                    else if(sum > target) q--;
16                    else{
17                        list.add(new ArrayList<>(Arrays.asList(nums[i],nums[j],nums[p],nums[q])));
18                        p++;
19                        q--;
20                        while(p < q && nums[p] == nums[p-1]) p++;
21                        while(p < q && nums[q] == nums[q+1]) q--;
22                    }
23                }
24                j++;
25                while(j < n && nums[j] == nums[j-1]) j++;
26            }
27        }
28        return list;
29    }
30}