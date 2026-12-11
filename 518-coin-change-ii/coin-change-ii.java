class Solution {
    public int dfs(int coins[], int ind, int n, int amount, int dp[][])
    {
        if(amount <= 0)
            return 1;
        if(ind >= n)
            return 0;
        if(dp[ind][amount] != -1)
            return dp[ind][amount];
        int notTake = dfs(coins, ind+1, n, amount, dp);
        int take = 0;
        if(coins[ind] <= amount)
            take = dfs(coins, ind, n, amount - coins[ind], dp);
        dp[ind][amount] = notTake + take;
        return notTake + take;
    }
    public int change(int amount, int[] coins)
    {
        int dp[][] = new int[coins.length][amount+1];
        for(int i=0; i<coins.length; i++){
            for(int j=0; j<amount+1; j++){
                dp[i][j] = -1;
            }
        }
        int a = dfs(coins, 0, coins.length, amount, dp);
        return a;
    }
}