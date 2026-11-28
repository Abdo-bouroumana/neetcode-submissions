// we will have a loop that 


class Solution {
    public int trap(int[] height) {
        int[] nextGreater = new int[height.length];
        int[] beforeGreater = new int[height.length];

        int max = 0;
        for(int i = 0; i < height.length; i++){
            if(max > height[i]) beforeGreater[i] = max;
            else {
                beforeGreater[i] = height[i];
                max = height[i];
            }
        }

        
        max = 0;
        for(int i = height.length - 1; i >= 0; i--){
            if(max > height[i]) nextGreater[i] = max;
            else {
                nextGreater[i] = height[i];
                max = height[i];
            }
            
        }

        int sum = 0;
        for(int i = 0; i < height.length; i++){
            int minWall = Math.min(nextGreater[i], beforeGreater[i]);
            if(minWall - height[i] > 0) sum += (minWall - height[i]);
        }
       

        
        return sum;

    }
}
