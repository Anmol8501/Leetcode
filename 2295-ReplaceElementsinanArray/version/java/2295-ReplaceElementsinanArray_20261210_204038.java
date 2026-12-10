// Last updated: 12/10/2026, 8:40:38 PM
1class Solution {
2    public int[] arrayChange(int[] nums, int[][] operations) {
3        HashMap<Integer, Integer> map = new HashMap<>();
4
5        for(int i = operations.length-1; i >=0; i--){
6            map.put(operations[i][0], map.getOrDefault(operations[i][1], operations[i][1]));
7        }
8        for(int i = 0; i < nums.length; i++){
9            nums[i] = map.getOrDefault(nums[i],nums[i]);
10        }
11        return nums;
12    }
13}