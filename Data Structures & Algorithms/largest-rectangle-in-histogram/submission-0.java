// each row can form a rectangle with his exact height (different width) if there is elements next to him with the same height or bigger
// so we will look for each element what is the width of the rectangle he can form with exactly his height


class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int[] afterSmaller = new int[n];
        int[] beforeSmaller = new int[n];
        Deque<Integer> monotonicStack = new ArrayDeque<>();

        for(int i = 0; i < n; i++){
            while(!monotonicStack.isEmpty() && heights[i] < heights[monotonicStack.peek()]){
                afterSmaller[monotonicStack.pop()] = i;
            }
            monotonicStack.push(i);
        }
        while(!monotonicStack.isEmpty()){
            afterSmaller[monotonicStack.pop()] = -1;
        }

        for(int i = n - 1; i >= 0; i--){
            while(!monotonicStack.isEmpty() && heights[i] < heights[monotonicStack.peek()]){
                beforeSmaller[monotonicStack.pop()] = i;
            }
            monotonicStack.push(i);
        }
        while(!monotonicStack.isEmpty()){
            beforeSmaller[monotonicStack.pop()] = -1;
        }

        int max = 0;
        for(int i = 0; i < n; i++){
            int rightIndex = (afterSmaller[i] != -1) ? afterSmaller[i] : n;
            int leftIndex = beforeSmaller[i];
            int rectangleSize = (rightIndex - leftIndex - 1) * heights[i];
            if(rectangleSize > max) max = rectangleSize;
        }

        return max;
    }
}
