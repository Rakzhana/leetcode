// Last updated: 28/12/2026, 14:17:02
1class Solution {
2    public void reverseString(char[] s) {
3        int low=0;
4        int high=s.length-1;
5        while(low<high){
6            char temp=s[low];
7            s[low]=s[high];
8            s[high]=temp;
9            low++;
10            high--;
11        }
12    }
13}