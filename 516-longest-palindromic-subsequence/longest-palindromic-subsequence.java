class Solution {
    public int dfs(String s, int ind1, int ind2, int n, int dp[][])
    {
        if(ind1 >= n || ind2 < 0)
            return 0;
        if(dp[ind1][ind2] != -1)
            return dp[ind1][ind2];
        int notTake1 = dfs(s, ind1+1, ind2, n, dp);
        int notTake2 = dfs(s, ind1, ind2-1, n, dp);
        int take = 0;
        if(s.charAt(ind1) == s.charAt(ind2))
            take = 1 + dfs(s, ind1+1, ind2-1, n, dp);
        dp[ind1][ind2] = Math.max(take, Math.max(notTake1, notTake2));
        return Math.max(take, Math.max(notTake1, notTake2));
    }
    public int longestPalindromeSubseq(String s)
    {
        int dp[][] = new int[s.length()][s.length()];
        for(int i=0; i<s.length(); i++){
            for(int j=0; j<s.length(); j++){
                dp[i][j] = -1;
            }
        }
        int a = dfs(s, 0, s.length()-1, s.length(), dp);
        return a;
    }
}