class Solution {
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minQueue = new PriorityQueue<>();
        for(int i = 0; i < nums.length; i++){
            minQueue.offer(nums[i]);
            if(minQueue.size() > k) minQueue.poll();
        }
        return minQueue.peek();
    }
}
