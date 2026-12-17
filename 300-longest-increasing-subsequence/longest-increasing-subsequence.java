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
        int dp[][] = new int[nums.length][nums.length];
        for(int i=0; i<nums.length; i++){
            for(int j=0; j<nums.length; j++){
                dp[i][j] = -1;
            }
        }
        int a = dfs(nums, 0, nums.length, -1, dp);
        return a;
    }
}