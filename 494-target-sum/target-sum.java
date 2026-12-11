class Solution {
    public int dfs(int nums[], int ind, int n, int target)
    {
        if(ind >= n){
            if(target == 0)
                return 1;
            return 0;
        }
        int add = dfs(nums, ind+1, n, target - nums[ind]);
        int subt = dfs(nums, ind+1, n, target + nums[ind]);
        return add + subt;
    }
    public int findTargetSumWays(int[] nums, int target)
    {
        int a = dfs(nums, 0, nums.length, target);
        return a;
    }
}