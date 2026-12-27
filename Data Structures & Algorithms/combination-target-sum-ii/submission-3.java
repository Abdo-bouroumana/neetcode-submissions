class Solution {
    public void backtracking(int[] nums, int target, int start, List<List<Integer>> result, List<Integer> list, int sum){
        for(int i = start; i < nums.length; i++){
            if(i > start && nums[i] == nums[i - 1]) continue;
            int newSum = sum + nums[i];
            if(newSum < target) {
                list.add(nums[i]);
                backtracking(nums, target, i + 1, result, list, newSum);
            }else if (newSum > target){
                continue;
            }else{
                list.add(nums[i]);
                result.add(new ArrayList<>(list));
            }
            list.remove(list.size() - 1);
        }
    }
    
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> result = new ArrayList<>();
        backtracking(candidates, target, 0, result, new ArrayList<>(), 0);
        // List<List<Integer>> output = new ArrayList<>();
        // for(List<Integer> r : result){
        //     output.add(r);
        // }
        
        return result;
    }
}