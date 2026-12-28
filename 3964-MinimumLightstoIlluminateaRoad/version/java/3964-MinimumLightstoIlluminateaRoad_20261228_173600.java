// Last updated: 12/28/2026, 5:36:00 PM
1class Solution {
2    public int minLights(int[] lights) {
3        int n = lights.length;
4        boolean[] bool = new boolean[n];
5        int coverage = 0;
6        int[] diff = new int[n+1];
7        int ans = 0;
8
9        for(int i = 0; i < n; i++){
10            int v = lights[i];
11            if(v > 0){
12                int str = Math.max(0, i - v);
13                int end = Math.min(n - 1, i + v);
14                diff[str]++;
15                diff[end+1]--;
16            }
17            
18        }
19        for (int i = 0; i < n; i++){
20            coverage += diff[i];
21            if(coverage > 0)
22                bool[i] = true;
23        }
24
25        for(int i = 0; i < n; i++){
26            if(!bool[i]){
27                int count = 0;
28                while(i < n && !bool[i]){
29                    count++;
30                    i++;
31                }
32                ans += (count-1)/3+1;
33            }
34        }
35        return ans;
36    }
37}