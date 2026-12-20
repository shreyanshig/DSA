class Solution {
    public int dfs(String word1, String word2, int ind1, int ind2, int n, int m, int dp[][])
    {
        if(ind2 >= m)
            return n - ind1;
        if(ind1 >= n)
            return m - ind2;
        if(dp[ind1][ind2] != -1)
            return dp[ind1][ind2];
        if(ind1 < n && word1.charAt(ind1) == word2.charAt(ind2))
            return dfs(word1, word2, ind1+1, ind2+1, n, m, dp);
        int insert = 1 + dfs(word1, word2, ind1, ind2+1, n, m, dp);
        int delete = 1 + dfs(word1, word2, ind1+1, ind2, n, m, dp);
        int replace = 1 + dfs(word1, word2, ind1+1, ind2+1, n, m, dp);
        dp[ind1][ind2] = Math.min(insert, Math.min(delete, replace));
        return Math.min(insert, Math.min(delete, replace));
    }
    public int minDistance(String word1, String word2)
    {
        int dp[][] = new int[word1.length()][word2.length()];
        for(int i=0; i<word1.length(); i++){
            for(int j=0; j<word2.length(); j++){
                dp[i][j] = -1;
            }
        }
        int a = dfs(word1, word2, 0, 0, word1.length(), word2.length(), dp);
        return a;
    }
}