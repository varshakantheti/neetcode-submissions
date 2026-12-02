class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,1);
        int sum = 0;
        int total = 0;
        for(int num : nums){
            sum+=num;
            int temp = sum - k;
            total += map.getOrDefault(temp,0);
            map.put(sum, map.getOrDefault(sum,0)+1);
        }
        return total;
    }
}