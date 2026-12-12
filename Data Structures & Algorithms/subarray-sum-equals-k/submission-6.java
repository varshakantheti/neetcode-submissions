class Solution {
    public int subarraySum(int[] nums, int k) {
        //prefix sum, count
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int ret=0;
        int total = 0;
        for(int num : nums){
            total += num;
            ret += map.getOrDefault(total-k,0);
            map.put(total, map.getOrDefault(total,0)+1);
        }
        return ret;
    }
}