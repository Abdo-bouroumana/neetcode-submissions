class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) return 0;
        PriorityQueue<Integer> queue = new PriorityQueue<>();
        for(int n : nums){
            queue.offer(n);
        }

        int max = 1;
        int count = 1;
        int prev = queue.poll();
        while(!queue.isEmpty()){
            int curr = queue.poll();
            if(curr == prev + 1) count++;
            else if (curr == prev){
                prev = curr;
                continue;
            }
            else{
                if(count > max) max = count;
                count = 1;
            }
            prev = curr;
        }

        if(count > max) return count;
        return max;

    }
}
