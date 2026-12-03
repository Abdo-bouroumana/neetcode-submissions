class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int[] result = new int[nums.length - k + 1];

        for(int i = 0; i < k; i++){
            maxHeap.offer(nums[i]);
        }
        result[0] = maxHeap.peek();

        int j = 0;
        for(int i = k; i < nums.length; i++){
            maxHeap.remove(nums[j]);
            maxHeap.offer(nums[i]);
            result[++j] = maxHeap.peek();
        }

        return result;

    }
}
