class Solution {
    public int dfs(int nums[], int ind, int n, int prev, int dp[][])
    {
        if(ind >= n)
            return 0;
        if(prev >= 0 && dp[ind][prev] != -1)
            return dp[ind][prev];
        int notTake = dfs(nums, ind+1, n, prev, dp);
        int take = 0;
        if(prev == -1 || nums[prev] < nums[ind])
            take = 1 + dfs(nums, ind+1, n, ind, dp);
        if(prev >= 0)
            dp[ind][prev] = Math.max(notTake, take);
        return Math.max(notTake, take);
    }
    public int lengthOfLIS(int[] nums)
    {
        int dp[][] = new int[nums.length+1][nums.length+1];
        for(int ind=nums.length-1; ind>=0; ind--){
            for(int prev=ind-1; prev>=-1; prev--){
                int notTake = dp[ind+1][prev+1];
                int take = 0;
                if(prev == -1 || nums[prev] < nums[ind])
                    take = 1 + dp[ind+1][ind+1];
                dp[ind][prev+1] = Math.max(notTake, take);
            }
        }
        return dp[0][0];
    }
}