class Solution {
    
    public static int maxProduct(int[] nums) {
        int max = nums[0];
        int min = 0;
        // int[] dp = new int[nums.length];
        int result = nums[0];

        for(int i = 1; i < nums.length; i++){
            int tmpMax = max;
            int tmpMin = min;
            max = Math.max(nums[i], Math.max(nums[i]*tmpMax, nums[i]*tmpMin));
            min = Math.min(nums[i], Math.min(nums[i]*tmpMax, nums[i]*tmpMin));
            if(max > result) result = max;
        }

        return result;
    }
}
