class Solution {
    public int lengthOfLongestSubstring(String s) {
        int slow = 0;
        int fast = 0;
        int count = 0;
        int maxLength = 0;
        Set<Character> charsSet = new HashSet<>();
        while(fast < s.length()){
            char c = s.charAt(fast);
            if(charsSet.contains(c)){
                if(count > maxLength) maxLength = count;
                while(charsSet.contains(c)){
                    charsSet.remove(s.charAt(slow));
                    slow++;
                    count--;
                }
            }
            charsSet.add(c);
            fast++;
            count++;
        }
        // if(charsSet.contains(c)){
        //         if(count > maxLength) maxLength = count;
        //         charsSet.clear();
        //         count = 0;
        //     }
        //     charsSet.add(c);   
        //     count++;
        return Math.max(count, maxLength);
    }
}
