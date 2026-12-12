class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        int max = 0;
        for(int num : nums){
            set.add(num);
        }
        for(int each : set){
            if(!set.contains(each-1)){
                int count = 1;
                while(set.contains(each+1)){
                    count++;
                    each++;
                }
                max = Math.max(count, max);
            }
        }
        return max;
    }
}
