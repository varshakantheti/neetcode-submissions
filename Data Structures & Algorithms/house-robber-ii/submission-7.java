class Solution {
    public int rob(int[] nums) {
        if(nums.length==1){
            return nums[0];
        }
        return Math.max(robHelper(nums, 0, nums.length-2), robHelper(nums, 1, nums.length-1));
    }
    public int robHelper(int[] nums, int start, int end){
        int one = nums[start];
        int two = nums[start];
        for(int i = start+1; i<=end; i++){
            if(i==start+1){
                two = Math.max(one,nums[i]);
            } else {
                int temp = two;
                two = Math.max(two,nums[i]+one);
                one = temp;
            }
        }
        return two;
    }
}
