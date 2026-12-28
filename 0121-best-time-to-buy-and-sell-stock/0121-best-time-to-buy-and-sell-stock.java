class Solution {
    public int maxProfit(int[] prices) {
        int n = prices.length;
        int minProfit = prices[0];
        int maxProfit = 0;

        for(int i = 0; i<n; i++){
            if(prices[i] < minProfit){
                minProfit = prices[i];
            }
            int profit = prices[i] - minProfit;
            maxProfit = Math.max(maxProfit, profit);
        }

        return maxProfit;
    }
}