class Solution {
    public int trap(int[] height) {
        int l = 0;
        int r = height.length -1;
        int lmax = 0;
        int rmax = 0;
        int ret = 0;
        int cur = l;
        while(l<r){
            lmax = Math.max(lmax, height[l]);
            rmax = Math.max(rmax, height[r]);
            //update ret
            if(height[cur] < lmax && height[cur]< rmax){
                ret += Math.min(lmax, rmax) - height[cur];
            }
            //move l or r 
            if(height[l]<=height[r]){
                l++;
                cur = l;
                
            } else {
                r--;
                cur = r;
                
            }
        }
        return ret;
    }
}
