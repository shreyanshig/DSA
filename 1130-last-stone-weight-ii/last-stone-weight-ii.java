class Solution {
    public int lastStoneWeightII(int[] stones)
    {
        int sum = 0;
        for(int i=0; i<stones.length; i++){
            sum += stones[i];
        }
        int target = sum / 2;
        int dp[] = new int[target+1];
        for(int ind=stones.length-1; ind>=0; ind--){
            for(int t=target; t>=0; t--){
                int notTake = dp[t];
                int take = 0;
                if(stones[ind] <= t)
                    take = stones[ind] + dp[t - stones[ind]];
                dp[t] = Math.max(notTake, take);
            }
        }
        return sum - 2 * dp[target];
    }
}