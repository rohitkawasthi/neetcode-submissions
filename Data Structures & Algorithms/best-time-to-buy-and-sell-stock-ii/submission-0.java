class Solution {
    public int maxProfit(int[] prices) {
        int buy = prices[0];
        int sell = 0;
        int maxProfit = 0;
        for(int i=1; i<prices.length; i++) {
            if(prices[i]<=buy || prices[i]<=sell) {
                if(sell != 0) {
                    maxProfit += (sell-buy);
                    sell = 0;
                }
                buy = prices[i];
            } else 
                if(prices[i]>sell) {
                    sell = prices[i];
                }
        }
        return sell-buy > 0 ? maxProfit+sell-buy : maxProfit;
    }
}
