// Last updated: 30/12/2026, 09:37:36
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        HashSet<Integer> set=new HashSet<>();
4        for(int num:nums)
5        {
6            if(set.contains(num))
7            return true;
8            set.add(num);
9        }
10        return false;
11    }
12}