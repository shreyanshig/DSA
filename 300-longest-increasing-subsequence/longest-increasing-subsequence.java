class Solution {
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