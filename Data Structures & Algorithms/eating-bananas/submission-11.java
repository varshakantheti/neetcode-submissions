class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        long max = Long.MIN_VALUE;
        long ret = 0;
        for(long pile : piles){
            max = Math.max(max, pile);
        }
        long l = 1;
        long r = max;
        while(l<=r){
            long mid = (l+r)/2;
            long hours = 0;
            for(long each : piles){
                hours += each/mid;
                if(each % mid !=0){
                    hours += 1;
                }
            }
            if(hours>h){
                l = mid +1;
            } else {
                ret = mid;
                r = mid -1;
            }
        }
        return (int)ret;
    }
}
