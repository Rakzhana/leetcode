// Last updated: 30/12/2026, 09:54:39
1class Solution {
2    public int maxProfit(int[] prices) {
3        int minprice=Integer.MAX_VALUE;
4        int maxprofit=0;
5        for(int price:prices)
6        {
7            if(price<minprice)
8            minprice=price;
9            else
10            maxprofit=Math.max(maxprofit,price-minprice);
11        }
12        return maxprofit;
13    }
14}