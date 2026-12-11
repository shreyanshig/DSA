class Solution {
    public int findTargetSumWays(int[] nums, int target)
    {
        int sum = 0;
        for(int i=0; i<nums.length; i++){
            sum += nums[i];
        }
        if((sum - target) < 0 || (sum - target) % 2 != 0)
            return 0;
        int dp[] = new int[((sum - target)/2)+1];
        dp[0] = 1;
        for(int ind=nums.length-1; ind>=0; ind--){
            for(int s2=(sum - target) / 2; s2>=0; s2--){
                int notTake = dp[s2];
                int take = 0;
                if(nums[ind] <= s2)
                    take = dp[s2 - nums[ind]];
                dp[s2] = notTake + take;
            }
        }
        return dp[(sum-target)/2];
    }
}