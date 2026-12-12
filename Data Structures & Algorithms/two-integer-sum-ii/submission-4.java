class Solution {
    public int[] twoSum(int[] numbers, int target) {
        int l = 0;
        int h = numbers.length - 1;
        while(true){
            if(numbers[l] + numbers[h] > target) h--;
            else if(numbers[l] + numbers[h] < target) l++;
            else break;
        }
        return new int[]{l + 1, h + 1};
    }
}
