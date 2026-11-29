class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] counts = new int[amount+1];
        for(int i=1; i<=amount; i++ ){
            int min = Integer.MAX_VALUE;
            for(int coin : coins){
                if(coin==i){
                    min = 1;
                    continue;
                } else if(i-coin>0 && counts[i-coin]!=-1){
                    min = Math.min(min, 1+ counts[i-coin]);
                }
            }
            if(min==Integer.MAX_VALUE){
                counts[i] = -1;
            } else {
                counts[i] = min;
            }
        }
        return counts[amount];
    }
    // 0 1 1
}
