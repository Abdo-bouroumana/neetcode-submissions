class Solution {
    
    public int backtracking(String s, String str, int i, Map<String, Integer> dpMap){
        if(i >= s.length() - 1) {
            if(i == s.length() - 1 && s.charAt(i) == '0') return 0;
            return 1;
        }
        if(dpMap.containsKey(str)) return dpMap.get(str);
        int left = 0;
        int right = 0;

        if(s.charAt(i) != '0' ) left = backtracking(s, str + s.substring(i, i+1), i+1, dpMap);
        int curr = s.charAt(i) - '0';
        int next = s.charAt(i + 1) - '0';
        if(curr == 1 || (curr == 2 && next < 7)) right = backtracking(s, str + s.substring(i, i + 2), i + 2, dpMap);
        dpMap.put(str, left + right);
        return left + right;
    }

    public int numDecodings(String s) {
        Map<String, Integer> dpMap = new HashMap<>();
        return backtracking(s, "", 0, dpMap);
        
    }
}