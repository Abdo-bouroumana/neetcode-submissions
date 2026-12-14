class Solution {
    public int findMax(Map<Character, Integer> charsFreq){
        int max = 0;
        for(int val : charsFreq.values()){
            max = Math.max(val, max);
        }
        return max;
    }
    public int characterReplacement(String s, int k) {
        Map<Character, Integer> charsFreq = new HashMap<>();
        int maxChars = 0;
        int fast = 0;
        int slow = 0;
        int maxLength = 0;
        int total = 0;
        while(fast < s.length()){
            total++;
            charsFreq.merge(s.charAt(fast), 1, Integer::sum);
            maxChars = Math.max(charsFreq.get(s.charAt(fast)), maxChars);
            if(total - maxChars > k){
                charsFreq.merge(s.charAt(slow), -1, Integer::sum);
                slow++;
                total--;
                maxChars = findMax(charsFreq);
            }
            maxLength = Math.max(total, maxLength);
            fast++;
        }

        return Math.max(total, maxLength);



    }
}
