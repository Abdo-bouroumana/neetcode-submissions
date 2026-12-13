// 0,2,0,3,1,0,1,3,2,1
       
class Solution {
    public int trap(int[] height) {
        int[] trapedWater = new int[height.length];
        int max = 0;
        for(int i = 0; i < height.length; i++){
            max = Math.max(height[i], max);
            trapedWater[i] = max;
        }
        max = 0;
        for(int i = height.length - 1; i >= 0; i--){
            max = Math.max(height[i], max);
            trapedWater[i] = Math.min(trapedWater[i], max);
        }

        int total = 0;
        for(int i = 0; i < height.length; i++){
            if(trapedWater[i] != height[i]) total += (trapedWater[i] - height[i]);
        }
        return total;
    }
}
