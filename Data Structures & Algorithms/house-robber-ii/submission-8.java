class Solution {
    public int rob(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        return Math.max(robHelper(nums,0, nums.length-2),robHelper(nums,1, nums.length-1));
    }
    public int robHelper(int[] nums, int start, int end){
        int prev = 0;
        int ancient = 0;
        for(int i=start; i<=end; i++){
            if(i==start){
                prev = nums[start];
            } else {
                int temp = Math.max(ancient+nums[i],prev);
                ancient = prev;
                prev = temp;
            }
        }
        return prev;
    }
}

