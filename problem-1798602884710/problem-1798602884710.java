// Last updated: 30/12/2026, 09:24:44
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n=nums.length;
4        int sum=0;
5        int total=n*(n+1)/2;
6        for(int num: nums)
7        {
8            sum+=num;
9        }
10        return total-sum;        
11    }
12}