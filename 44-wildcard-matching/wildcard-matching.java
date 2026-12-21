class Solution {
    public boolean isMatch(String s, String p)
    {
        int n = s.length();
        int m = p.length();
        int dp[][] = new int[s.length()+1][p.length()+1];
        for(int i=0; i<n; i++){
            dp[i][m] = 0;
        }
        dp[n][m] = 1;
        for(int j=m-1; j>=0; j--){
            if(p.charAt(j) == '*')
                dp[n][j] = dp[n][j+1];
            else
                dp[n][j] = 0;
        }
        for(int i=n-1; i>=0; i--){ 
            for(int j=m-1; j>=0; j--){
                if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?')
                    dp[i][j] = dp[i+1][j+1];
                else if(p.charAt(j) == '*'){
                    int takeEmpty = dp[i][j+1];
                    int take = dp[i+1][j];
                    if(takeEmpty == 1 || take == 1)
                        dp[i][j] = 1;
                    else
                        dp[i][j] = 0;
                }
                else
                    dp[i][j] = 0;
            }
            System.out.println(dp[0][0]);
        }
        if(dp[0][0] == 1)
            return true;
        return false;
    }
}