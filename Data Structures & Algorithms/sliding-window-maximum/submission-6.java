class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        TreeMap<Integer, Integer> treeMap = new TreeMap<>();
        for(int i = 0; i < k; i++){
            treeMap.merge(nums[i], 1, Integer::sum);
        }
        
        int[] max = new int[nums.length - k + 1]; 
        max[0] = treeMap.lastKey();
        int index = 1;

        int i = k;
        int j = 0;
        while(i < nums.length){
            treeMap.merge(nums[j], -1, Integer::sum);
            if(treeMap.get(nums[j]) == 0) treeMap.remove(nums[j]);
            treeMap.merge(nums[i], 1, Integer::sum);
            i++;
            j++;
            max[index++] = treeMap.lastKey();
        }
        

        return max;
    }

}
