class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length;
        boolean found = false;
        int i, j;
        for(i = 0; i < n - 1; i++){
            for(j = i + 1; j < n; j++){
                if(nums[i] == nums[j]) {
                    found = true;
                    break;
                }
            }
            if(found) break;
        }
        return nums[i];

    }
}
