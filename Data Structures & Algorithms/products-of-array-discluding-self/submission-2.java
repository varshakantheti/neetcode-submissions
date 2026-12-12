class Solution {
    public int[] productExceptSelf(int[] nums) {
        int [] ret = new int[nums.length];
        int temp = 1;
        for(int i=0; i<nums.length; i++){
            if(i==0){
                ret[i] = 1;
            } else {
                ret[i] = ret[i-1] * nums[i-1];
            }
        }
        for(int i = nums.length-1; i>=0; i--){
            if(i==nums.length-1){
                temp = 1;
            } else {
                temp = temp * nums[i+1];
            }
            ret[i] = temp * ret[i];
        }
        return ret;
    }
    // 1 2 4 6
    // 1 1 2 8
    // 48 24 6 1
    //48 24 12 8
}  
