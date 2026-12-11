class Solution {
    public int dfs(int nums[], int ind, int n, int s2, int dp[][])
    {
        if(ind >= n){
            if(s2 == 0)
                return 1;
            return 0;
        }
        if(dp[ind][s2] != -1)
            return dp[ind][s2];
        int notTake = dfs(nums, ind+1, n, s2, dp);
        int take = 0;
        if(nums[ind] <= s2)
            take = dfs(nums, ind+1, n, s2 - nums[ind], dp);
        dp[ind][s2] = notTake + take;
        return notTake + take;
    }
    public int findTargetSumWays(int[] nums, int target)
    {
        int sum = 0;
        for(int i=0; i<nums.length; i++){
            sum += nums[i];
        }
        if((sum - target) < 0 || (sum - target) % 2 != 0)
            return 0;
        int dp[][] = new int[nums.length][((sum - target)/2)+1];
        for(int i=0; i<nums.length; i++){
            for(int j=0; j<((sum - target)/2)+1; j++){
                dp[i][j] = -1;
            }
        }
        int a = dfs(nums, 0, nums.length, (sum - target) / 2, dp);
        return a;
    }
}