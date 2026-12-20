class Solution {
    public int minDistance(String word1, String word2)
    {
        int n = word1.length();
        int m = word2.length();
        int dp[][] = new int[n+1][m+1];
        for(int ind1=0; ind1<n; ind1++){
            dp[ind1][m] = n - ind1;
        }
        for(int ind2=0; ind2<m; ind2++){
            dp[n][ind2] = m - ind2;
        }
        for(int ind1=n-1; ind1>=0; ind1--){
            for(int ind2=m-1; ind2>=0; ind2--){
                if(ind1 < n && word1.charAt(ind1) == word2.charAt(ind2))
                    dp[ind1][ind2] = dp[ind1+1][ind2+1];
                else{
                    int insert = 1 + dp[ind1][ind2+1];
                    int delete = 1 + dp[ind1+1][ind2];
                    int replace = 1 + dp[ind1+1][ind2+1];
                    dp[ind1][ind2] = Math.min(insert, Math.min(delete, replace));
                }
            }
        }
        return dp[0][0];
    }
}