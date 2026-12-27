class Solution {
    public void backtracking(int[] nums, int target, int start, List<List<Integer>> result, List<Integer> list, int sum){
        for(int i = start; i < nums.length; i++){
            int newSum = sum + nums[i];
            if(newSum < target) {
                list.add(nums[i]);
                backtracking(nums, target, i, result, list, newSum);
            }else if (newSum > target){
                continue;
            }else{
                list.add(nums[i]);
                result.add(new ArrayList<>(list));
            }
            list.remove(list.size() - 1);
        }
    }

    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result = new ArrayList<>();
        backtracking(nums, target, 0, result, new ArrayList<>(), 0);
        return result;
    }
}
