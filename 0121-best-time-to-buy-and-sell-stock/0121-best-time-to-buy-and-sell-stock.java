class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int minP = Integer.MAX_VALUE;
        int ans = 0;
        for(int i=0; i<n; i++){
            if(prices[i]<minP) minP = prices[i];
            int profit = prices[i]-minP;
            ans = Math.max(ans, profit);
        }
        return ans;
    }
}