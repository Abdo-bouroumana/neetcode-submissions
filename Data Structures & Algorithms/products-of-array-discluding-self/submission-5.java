class Solution {
    public int[] productExceptSelf(int[] nums) {
        if(nums.length == 1) return nums;
        int n = nums.length;
        int[] leftToRight = new int[n];
        int[] rightToLeft = new int[n];

        int product = 1;
        for(int i = 0; i < n; i++){
            product *= nums[i];
            leftToRight[i] = product;
        }

        product = 1;
        for(int i = n - 1; i >= 0; i--){
            product *= nums[i];
            rightToLeft[i] = product;
        }

        int[] output = new int[n];
        for(int i = 0; i < n; i++){
            if(i == 0) output[i] = rightToLeft[i + 1];
            else if(i == n - 1) output[i] = leftToRight[i - 1];
            else output[i] = leftToRight[i - 1] * rightToLeft[i + 1];
        }

        return output;
    }
}  
