// 0,2,0,3,1,0,1,3,2,1
       
class Solution {
    public int trap(int[] height) {
        int l = 0;
        int r = height.length - 1;
        int maxL = height[l];
        int maxR = height[r];
        int count = 0;
        while(l < r){
            if(maxL < maxR){
                if(maxL - height[l] > 0) count += (maxL - height[l]);
                l++;
                maxL = Math.max(maxL, height[l]);
            }else{
                if(maxR - height[r] > 0) count += (maxR - height[r]);
                 r--;
                maxR = Math.max(maxR, height[r]);
               
            }
        }

        return count;
    }
}
