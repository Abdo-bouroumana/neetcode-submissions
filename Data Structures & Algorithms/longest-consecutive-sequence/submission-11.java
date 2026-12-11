class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0) return 0;
        Set<Integer> startNums = new HashSet<>();
        Set<Integer> checkingSet = new HashSet<>();
        for(int n : nums){
            checkingSet.add(n);
            startNums.add(n);
        }

        for(int n : nums){
            if(!startNums.contains(n)) continue;
            int toRemove = n + 1;
            while(startNums.contains(toRemove)){
                startNums.remove(toRemove);
                toRemove = toRemove + 1;
            }
        }

        int max = 1;
        int count = 1;
        for(int start : startNums){
            int lookingFor = start + 1;
            while(checkingSet.contains(lookingFor)){
                count++;
                lookingFor += 1;
            }
            if(count > max) max = count;
            count = 1;
        }

        return max;


    }
}
