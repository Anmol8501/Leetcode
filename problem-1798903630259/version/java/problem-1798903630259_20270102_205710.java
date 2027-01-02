// Last updated: 1/2/2027, 8:57:10 PM
1class Solution {
2    public int scoresSum(int[] nums) {
3        int sum = 0;
4        for(int num : nums){
5            int[] arr = new int[10];
6            while(num > 0){
7                int a = num%10;
8                num /= 10;
9                arr[a]++;
10            }
11            for(int i = 1; i < 10; i++){
12                if(arr[i] > 1)
13                    sum += arr[i]*i;
14            }
15        }
16        return sum;
17    }
18}