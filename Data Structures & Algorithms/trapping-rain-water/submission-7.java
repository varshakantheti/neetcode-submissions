class Solution {
    public int trap(int[] height) {
        int lmax = 0;
        int rmax = 0;
        int l = 0;
        int r = height.length-1;
        int total = 0;
        while(l<r){
            if(height[l]<=height[r]){
                lmax = Math.max(lmax, height[l]);
                if(lmax - height[l]  > 0){
                    total += lmax - height[l];
                }
                l++;
            } else {
                rmax = Math.max(rmax, height[r]);
                if(rmax - height[r] >0){
                    total += rmax - height[r];
                }
                r--;
            }  
        }
        return total;
    }
}
//[0,2,0,3,1,0,1,3,2,1]
