class Solution {
    public int change(int amount, int[] coins)
    {
        int dp[][] = new int[coins.length+1][amount+1];
        for(int ind=0; ind<coins.length+1; ind++){
            dp[ind][0] = 1;
        }
        for(int ind=coins.length-1; ind>=0; ind--){
            for(int amt=1; amt<=amount; amt++){
                int notTake = dp[ind+1][amt];
                int take = 0;
                if(coins[ind] <= amt)
                    take = dp[ind][amt - coins[ind]];
                dp[ind][amt] = notTake + take;
            }
        }
        return dp[0][amount];
    }
}