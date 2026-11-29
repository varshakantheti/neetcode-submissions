class Solution {
    public int rob(int[] nums) {
        int max = nums[0];
        for(int i = 1; i<nums.length;i++){
            if(i==1){
                nums[i] = Math.max(nums[i-1], nums[i]);
            } else {
                nums[i] = Math.max(nums[i-1], nums[i]+nums[i-2]);
            }
        }
        max = nums[nums.length-1];
        return max;
    }
}


