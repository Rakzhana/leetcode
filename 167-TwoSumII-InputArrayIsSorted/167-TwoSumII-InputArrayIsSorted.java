// Last updated: 30/12/2026, 10:20:35
1class Solution {
2    public int[] twoSum(int[] numbers, int target) {
3        int left=0;
4        int right=numbers.length-1;
5        while(left<right)
6        {
7            int sum = numbers[left]+numbers[right];
8            if(sum==target)
9            return new int[]{left+1,right+1};
10            else if(sum<target)
11            left++;
12            else
13            right--;
14        }
15        return new int[]{-1,-1};
16    }
17}