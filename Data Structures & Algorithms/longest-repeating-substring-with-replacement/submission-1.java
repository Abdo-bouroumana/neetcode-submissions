class Solution {
    public int findMax(int[] charsFreq){
        int max = 0;
        for(int val : charsFreq){
            max = Math.max(val, max);
        }
        return max;
    }
    public int characterReplacement(String s, int k) {
        int[] charsFreq = new int[26];
        int maxChars = 0;
        int secondMaxChars = 0;
        int fast = 0;
        int slow = 0;
        int maxLength = 0;
        int total = 0;
        while(fast < s.length()){
            total++;
            char c = Character.toLowerCase(s.charAt(fast)); 
            charsFreq[c - 'a']++;
            maxChars = Math.max(charsFreq[c - 'a'], maxChars);
            if(total - maxChars > k){
                char cSlow = Character.toLowerCase(s.charAt(slow)); 
                charsFreq[cSlow - 'a']--;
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
