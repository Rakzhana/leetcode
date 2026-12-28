// Last updated: 28/12/2026, 15:10:42
1class Solution {
2    public void sortColors(int[] nums) {
3        int low=0;
4        int high=nums.length-1;
5        int mid=0;
6        while(mid<=high)
7        {
8            if(nums[mid]==0)
9            {
10                int temp=nums[low];
11                nums[low]=nums[mid];
12                nums[mid]=temp;
13                mid++;
14                low++;
15            }
16            else if(nums[mid]==1)
17            {
18                mid++;
19            }
20            else{
21                int temp=nums[mid];
22                nums[mid]=nums[high];
23                nums[high]=temp;
24                high--;
25            }
26        }
27    }
28}