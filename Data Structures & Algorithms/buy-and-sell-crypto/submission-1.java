class Solution {
    public int maxProfit(int[] prices) {
        int maxProfit = 0;
        int n = prices.length;
        int lowest = prices[0];

        for(int i = 1;i<n;i++){
            maxProfit = Math.max(maxProfit, prices[i]-lowest);
            lowest = Math.min(prices[i],lowest);
        }
        return maxProfit;
        
    }
}
