// i go forward if we still not have all the character of t in the substring between i and j
// j go forward if we have all character of t in the current substring 

class Solution {
    public String minWindow(String s, String t) {
        Map<Character, Integer> tFreq = new HashMap<>();
        List<String> results = new ArrayList<>();
        for(char c : t.toCharArray()){
            tFreq.merge(c, 1, Integer::sum);
        }

        int zeros = 0;
        int i = 0;
        int j = 0;
        while(i < s.length() || zeros == tFreq.size()){

            while(zeros == tFreq.size()){
                if(tFreq.containsKey(s.charAt(j))){
                    tFreq.merge(s.charAt(j), 1, Integer::sum);
                    if(tFreq.get(s.charAt(j)) > 0) zeros--;
                }

                if(zeros != tFreq.size()) results.add(s.substring(j, i));
                j++;
            }

            if(i < s.length() && tFreq.containsKey(s.charAt(i))){
                tFreq.merge(s.charAt(i), -1, Integer::sum);
                if(tFreq.get(s.charAt(i)) == 0) zeros++;
                i++;
            }else{
                i++;
            }

        }

        int index = 0;
        for(int k = 1; k < results.size(); k++){
            if(results.get(k).length() < results.get(index).length()) index = k;
        }

        if(results.isEmpty()) return "";
        return results.get(index);
    }
}
