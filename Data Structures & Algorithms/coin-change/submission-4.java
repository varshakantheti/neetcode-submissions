class Solution {
    public int coinChange(int[] coins, int amount) {
        int[] track = new int[amount+1];
        Arrays.fill(track,amount+1);
        track[0] = 0;
        for(int i = 1; i<=amount; i++){
            for(int coin : coins){
                if(i-coin >= 0){
                    if(track[i-coin]!= amount+1){
                        track[i] = Math.min(track[i], track[i-coin] + 1);
                    }
                }
            }
        }
        if(track[amount]==amount+1){
            return -1;
        }
        return track[amount];
    }
}
// 
