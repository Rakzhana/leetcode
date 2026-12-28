// Last updated: 28/12/2026, 14:45:29
1class Solution {
2    public boolean isPalindrome(String s) {
3        s=s.toLowerCase();
4        int low=0;
5        int high=s.length()-1;
6        while(low<high){
7        if(!Character.isLetterOrDigit(s.charAt(low)))
8        low++;
9        else if(!Character.isLetterOrDigit(s.charAt(high)))
10        high--;
11        else{
12            if(s.charAt(low)!=s.charAt(high))
13            return false;
14        
15        low++;
16        high--;
17        }
18        }
19        return true;
20    }
21}