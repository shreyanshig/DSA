class Solution {
    public int dfs(String s, String p, int i, int j, int n, int m, int dp[][])
    {
        if(i >= n || j >= m){
            if(i >= n && j >= m)
                return 1;
            if(j < m){
                for(int k=j; k<m; k++){
                    if(p.charAt(k) != '*')
                        return 0;
                }
                return 1;
            }
            return 0;
        }
        if(dp[i][j] != -1)
            return dp[i][j];
        if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?'){
            dp[i][j] = dfs(s, p, i+1, j+1, n, m, dp);
            return dp[i][j];
        }
        else if(p.charAt(j) == '*'){
            int takeEmpty = dfs(s, p, i, j+1, n, m, dp);
            int take = dfs(s, p, i+1, j, n, m, dp);
            if(takeEmpty == 1 || take == 1)
                dp[i][j] = 1;
            else
                dp[i][j] = 0;
        }
        else
            dp[i][j] = 0;
        return dp[i][j];
    }
    public boolean isMatch(String s, String p)
    {
        int dp[][] = new int[s.length()][p.length()];
        for(int i=0; i<s.length(); i++){
            for(int j=0; j<p.length(); j++){
                dp[i][j] = -1;
            }
        }
        int a = dfs(s, p, 0, 0, s.length(), p.length(), dp);
        if(a == 1)
            return true;
        return false;
    }
}