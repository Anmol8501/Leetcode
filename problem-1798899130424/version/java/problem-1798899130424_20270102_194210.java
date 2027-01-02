// Last updated: 1/2/2027, 7:42:10 PM
1class Solution {
2    public int secondHighest(String s) {
3        int[] arr = new int[10];
4
5        for(char ch : s.toCharArray()){
6            if(ch-'0' >= 0 && ch-'0' <= 9)
7                arr[ch-'0']++;
8        }
9        boolean bool = false;
10        for(int i = 9; i >= 0; i--){
11            if(bool && arr[i] != 0)
12                return i;
13            if(arr[i] != 0) bool = true;
14        }
15        return -1;
16    }
17}