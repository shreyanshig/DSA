class Solution {
    public int dfs(String text1, String text2, int ind1, int ind2, int n, int m, int dp[][])
    {
        if(ind2 >= m || ind1 >= n)
            return 0;
        if(dp[ind1][ind2] != -1)
            return dp[ind1][ind2];
        int notTake1 = dfs(text1, text2, ind1+1, ind2, n, m, dp);
        int notTake2 = dfs(text1, text2, ind1, ind2+1, n, m, dp);
        int take = 0;
        if(text1.charAt(ind1) == text2.charAt(ind2))
            take = 1 + dfs(text1, text2, ind1+1, ind2+1, n, m, dp);
        dp[ind1][ind2] = Math.max(Math.max(notTake1, notTake2), take);
        return Math.max(Math.max(notTake1, notTake2), take);

    }
    public int longestCommonSubsequence(String text1, String text2)
    {
        int dp[][] = new int[text1.length()][text2.length()];
        for(int i=0; i<text1.length(); i++){
            for(int j=0; j<text2.length(); j++){
                dp[i][j] = -1;
            }
        }
        int a = dfs(text1, text2, 0, 0, text1.length(), text2.length(), dp);
        return a;
    }
}