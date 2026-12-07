class Solution {
    public int maxProfit(int[] prices) {
        int min = prices[0];
        int ret = 0;
        for(int price : prices){
            if(price>min){
                ret = Math.max(price-min, ret);
            }
            min = Math.min(min,price);
        }
        return ret;
    }
}
