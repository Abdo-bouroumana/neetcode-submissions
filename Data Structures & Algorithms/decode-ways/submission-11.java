class Solution {
    
    public int backtracking(String s, String str, int i, int[] dp){
        if(i >= s.length() - 1) {
            if(i == s.length() - 1 && s.charAt(i) == '0') return 0;
            return 1;
        }
        if(dp[str.length()] != -1) return dp[str.length()];
        int left = 0;
        int right = 0;

        if(s.charAt(i) != '0' ) left = backtracking(s, str + s.substring(i, i+1), i+1, dp);
        int curr = s.charAt(i) - '0';
        int next = s.charAt(i + 1) - '0';
        if(curr == 1 || (curr == 2 && next < 7)) right = backtracking(s, str + s.substring(i, i + 2), i + 2, dp);
        dp[str.length()] = left + right;
        return dp[str.length()] ;
    }

    public int numDecodings(String s) {
        int[] dp = new int[s.length()];
        Arrays.fill(dp, -1);
        return backtracking(s, "", 0, dp);
        
    }
}