class Solution {
    public int trap(int[] height) {
        int total = 0;
        int lmax = 0;
        int rmax = 0;
        int l = 0;
        int r = height.length -1;
        while(l<=r){
            if(lmax<=rmax){
                lmax = Math.max(height[l], lmax);
                int temp = Math.min(lmax, rmax) - height[l];
                l++;
                if(temp>0){
                    total += temp;
                }
            } else {
                rmax = Math.max(height[r], rmax);
                int temp = Math.min(lmax, rmax) - height[r];
                r--;
                if(temp>0){
                    total += temp;
                }
            }
        }
        return total;
    }
}
//[0,2,0,3,1,0,1,3,2,1]
