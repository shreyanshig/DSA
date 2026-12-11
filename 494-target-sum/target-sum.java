class Solution {
    public int dfs(int nums[], int ind, int n, int s2)
    {
        if(ind >= n){
            if(s2 == 0)
                return 1;
            return 0;
        }
        int notTake = dfs(nums, ind+1, n, s2);
        int take = 0;
        if(nums[ind] <= s2)
            take = dfs(nums, ind+1, n, s2 - nums[ind]);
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
        int a = dfs(nums, 0, nums.length, (sum - target) / 2);
        return a;
    }
}