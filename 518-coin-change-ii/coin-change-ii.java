class Solution {
    public int change(int amount, int[] coins)
    {
        int dp[] = new int[amount+1];
        dp[0] = 1;
        for(int ind=coins.length-1; ind>=0; ind--){
            for(int amt=1; amt<=amount; amt++){
                int notTake = dp[amt];
                int take = 0;
                if(coins[ind] <= amt)
                    take = dp[amt - coins[ind]];
                dp[amt] = notTake + take;
            }
        }
        return dp[amount];
    }
}