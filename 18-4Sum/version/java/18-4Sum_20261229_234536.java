// Last updated: 12/29/2026, 11:45:36 PM
1class Solution {
2    public List<List<Integer>> fourSum(int[] nums, int target) {
3        List<List<Integer>> list = new ArrayList<>();
4        int n = nums.length; 
5        if(nums==null || nums.length<4){
6            return list;
7        }
8        Arrays.sort(nums);
9        for(int w = 0; w < n; w++){
10            if(w > 0 && nums[w] == nums[w-1]) continue;
11
12            for(int x = w+1; x < n; x++){
13                if(x > w+1 && nums[x] == nums[x-1]) continue;
14
15                for(int y = x+1; y < n; y++){
16                    if(y > x+1 && nums[y] == nums[y-1]) continue;
17
18                    for(int z = y+1; z < n; z++){
19                        if(z > y+1 && nums[z] == nums[z-1]) continue;
20
21                        if((long)nums[w]+nums[x]+nums[y]+nums[z] == target){
22                            List<Integer> li = new ArrayList<>();
23                            li.add(nums[w]);
24                            li.add(nums[x]);
25                            li.add(nums[y]);
26                            li.add(nums[z]);
27                            list.add(li);
28                        } 
29                    }
30                }
31            }
32        }
33        return list;
34    }
35}