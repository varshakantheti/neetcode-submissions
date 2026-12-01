class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> ret = new ArrayList<List<Integer>>();
        int target = 0;
        int i = 0;
        while(i<nums.length-2){
            target = nums[i] * -1;
            int l = i+1;
            int r = nums.length-1;
            while(l<r){
                if(nums[l]+nums[r]==target){
                    ArrayList<Integer> temp = new ArrayList<>();
                    temp.add(nums[i]);
                    temp.add(nums[l]);
                    temp.add(nums[r]);
                    ret.add(temp);
                    l++;
                    while(nums[l]==nums[l-1]){
                        l++;
                        if(l>=r){
                            break;
                        }
                    }
                    r--;
                    while(r!=nums.length-1 && nums[r]==nums[r+1]){
                        r--;
                        if(r<=l){
                            break;
                        }
                    }
                } else if (nums[l]+nums[r]<target){
                    l++;
                    while(nums[l]==nums[l-1]){
                        l++;
                        if(l>=r){
                            break;
                        }
                    }
                } else {
                    r--;
                    while(r!=nums.length-1 && nums[r]==nums[r+1]){
                        r--;
                        if(r<=l){
                            break;
                        }
                    }
                }
            }
            i++;
            while(i!=0 && i<nums.length-2 && nums[i]==nums[i-1]){
                i++;
            }
        }
        return ret;
    }
}
