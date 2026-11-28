// we will have a loop that 


class Solution {
    public int trap(int[] height) {
        int[] nextGreater = new int[height.length];
        int[] beforeGreater = new int[height.length];

        int max1 = 0;
        int max2 = 0;
        for(int i = 0, j = height.length - 1; i < height.length && j >= 0; i++, j--){
            if(max1 > height[i]) beforeGreater[i] = max1;
            else {
                beforeGreater[i] = height[i];
                max1 = height[i];
            }

            if(max2 > height[j]) nextGreater[j] = max2;
            else {
                nextGreater[j] = height[j];
                max2 = height[j];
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
