class Solution {
    public boolean isMatch(String s, String p) {
        int m = s.length();
        int n = p.length();

        boolean[][] dp = new boolean[m+1][n+1];
        dp[0][0] = true;

        for(int i=0; i<=m; i++){
            for(int j=1; j<=n; j++){
                char c = p.charAt(j-1);

                if(c == '*') {
                    dp[i][j] = dp[i][j-2];

                    if(i>0 && (p.charAt(j-2) == '.' || p.charAt(j-2) == s.charAt(i-1))) {
                        if(dp[i-1][j]){
                            dp[i][j] = true;
                        }
                    }
                }else if(i>0 && (c == '.' || c == s.charAt(i-1))) {
                    dp[i][j] = dp[i-1][j-1];
                }
            }
        }

        return dp[m][n];
    }
}