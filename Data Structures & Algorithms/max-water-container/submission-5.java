class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int h = heights.length - 1;

        int max = 0;
        while(l<h){
            int min = Math.min(heights[l], heights[h]);
            int dist = h - l;
            if(dist * min > max) max = dist * min;

            if(heights[l] > heights[h]) h--;
            else l++;
        }
        return max;
    }
}
