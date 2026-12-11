class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> freqMap = new HashMap<>();
        for(int e : nums){
            freqMap.merge(e, 1, Integer::sum);
        }

        PriorityQueue<Map.Entry<Integer, Integer>> maxQueue = new PriorityQueue<>((a, b) ->
            Integer.compare(b.getValue(), a.getValue())
        );

        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()){
            maxQueue.offer(entry);
        }

        int[] result = new int[k];
        for(int i = 0; i < k; i++){
            result[i] = maxQueue.poll().getKey();
        }
        return result;

    }
}
