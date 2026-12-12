class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        Set<Integer> twoSumSet = new HashSet<>();
        Set<List<Integer>> resultSet = new HashSet<>();

        Arrays.sort(nums);
        for(int i = 0; i < nums.length; i++){
            int target = 0 - nums[i];
            for(int j = i + 1; j < nums.length; j++){
                if(twoSumSet.contains(target - nums[j])) {
                    resultSet.add(new ArrayList<>(List.of(nums[i], nums[j], target - nums[j])));
                }
                twoSumSet.add(nums[j]);
            }
            twoSumSet.clear();
        }

        List<List<Integer>> result = new ArrayList<>();
        for(List<Integer> s : resultSet){
            result.add(s);
        }

        return result;
    }
}
