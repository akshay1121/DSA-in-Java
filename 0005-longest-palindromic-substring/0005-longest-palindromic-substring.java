class Solution {
    public String longestPalindrome(String s) {
        int n = s.length();
        boolean [][]dp = new boolean[n+1][n+1];
        int maxLen = 1;
        int start = 0;
        for(int i=0;i<n;i++){
            dp[i][i]=true;
        }
         for (int len = 2; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                if (s.charAt(i) == s.charAt(j)) {
                    if (len == 2 || dp[i + 1][j - 1]) {
                        dp[i][j] = true;
                        if (len > maxLen) {
                            maxLen = len;
                            start = i;
                        }
                    }
                }
            }
        }

        return s.substring(start, start + maxLen);


   }
}