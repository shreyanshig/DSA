class Solution {
    public int longestPalindromeSubseq(String s)
    {
        int dp[][] = new int[s.length()+1][s.length()+1];
        for(int ind1=s.length()-1; ind1>=0; ind1--){
            for(int ind2=1; ind2<s.length()+1; ind2++){
                int notTake1 = dp[ind1+1][ind2];
                int notTake2 = dp[ind1][ind2-1];
                int take = 0;
                if(s.charAt(ind1) == s.charAt(ind2-1))
                    take = 1 + dp[ind1+1][ind2-1];
                dp[ind1][ind2] = Math.max(take, Math.max(notTake1, notTake2));
            }
        }
        return dp[0][s.length()];
    }
}