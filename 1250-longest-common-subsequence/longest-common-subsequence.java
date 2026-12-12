class Solution {
    public int longestCommonSubsequence(String text1, String text2)
    {
        int dp[][] = new int[text1.length()+1][text2.length()+1];
        for(int ind1=0; ind1<text1.length(); ind1++){
            dp[ind1][text2.length()] = 0;
        }
        for(int ind2=0; ind2<text2.length(); ind2++){
            dp[text1.length()][ind2] = 0;
        }
        for(int ind1=text1.length()-1; ind1>=0; ind1--){
            for(int ind2=text2.length()-1; ind2>=0; ind2--){
                int notTake1 = dp[ind1+1][ind2];
                int notTake2 = dp[ind1][ind2+1];
                int take = 0;
                if(text1.charAt(ind1) == text2.charAt(ind2))
                    take = 1 + dp[ind1+1][ind2+1];
                dp[ind1][ind2] = Math.max(Math.max(notTake1, notTake2), take);
            }
        }
        return dp[0][0];
    }
}