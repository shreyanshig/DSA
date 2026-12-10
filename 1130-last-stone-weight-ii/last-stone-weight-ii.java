class Solution {
    public int dfs(int stones[], int ind, int n, int target, int dp[][])
    {
        if(ind >= n)
            return 0;
        if(dp[ind][target] != -1)
            return dp[ind][target];
        int notTake = dfs(stones, ind+1, n, target, dp);
        int take = 0;
        if(stones[ind] <= target)
            take = stones[ind] + dfs(stones, ind+1, n, target - stones[ind], dp);
        dp[ind][target] = Math.max(notTake, take);
        return Math.max(notTake, take);
    }
    public int lastStoneWeightII(int[] stones)
    {
        int sum = 0;
        for(int i=0; i<stones.length; i++){
            sum += stones[i];
        }
        int target = sum / 2;
        int dp[][] = new int[stones.length][target+1];
        for(int i=0; i<stones.length; i++){
            for(int j=0; j<target+1; j++){
                dp[i][j] = -1;
            }
        }
        int s1 = dfs(stones, 0, stones.length, target, dp);
        return sum - 2 * s1;
    }
}