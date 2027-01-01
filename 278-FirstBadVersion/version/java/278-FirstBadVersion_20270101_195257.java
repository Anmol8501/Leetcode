// Last updated: 1/1/2027, 7:52:57 PM
1/* The isBadVersion API is defined in the parent class VersionControl.
2      boolean isBadVersion(int version); */
3
4public class Solution extends VersionControl {
5    public int firstBadVersion(int n) {
6        int start=1,end=n;
7        while(start<=end){
8            int firstBad=start+(end-start)/2;
9            if(isBadVersion(firstBad)) end=firstBad-1;
10            else start=firstBad+1;
11
12        }
13        return start;
14    }
15}