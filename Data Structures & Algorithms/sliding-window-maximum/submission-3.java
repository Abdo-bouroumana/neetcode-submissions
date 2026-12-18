class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        PriorityQueue<Integer> queue = new PriorityQueue<>(Comparator.reverseOrder());
        List<Integer> max = new ArrayList<>();
        for(int i = 0; i < k; i++){
            queue.offer(nums[i]);
        }
        max.add(queue.peek());
        int i = k;
        int j = 0;
        while(i < nums.length){
            queue.remove(nums[j++]);
            queue.add(nums[i++]);
            max.add(queue.peek());
        }
        int[] resultMax = max.stream()
                .mapToInt(Integer::intValue)
                .toArray();

        return resultMax;



        
    }
}
