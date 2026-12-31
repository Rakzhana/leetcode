// Last updated: 31/12/2026, 14:28:40
1class Solution {
2    public int trap(int[] height) {
3        if(height==null || height.length==0)
4        return 0;
5        int left=0;
6        int right=height.length-1;
7        int leftmax=height[left];
8        int rightmax=height[right];
9        int water=0;
10        while(left<right)
11        {
12            if(leftmax<rightmax)
13            {
14                left++;
15                leftmax=Math.max(leftmax,height[left]);
16                water+=leftmax-height[left];
17            }
18            else
19            {
20                right--;
21                rightmax=Math.max(rightmax,height[right]);
22                water+=rightmax-height[right];
23            }
24        }
25        return water;
26
27    }
28}