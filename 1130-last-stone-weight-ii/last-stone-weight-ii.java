class Solution {
    public int lastStoneWeightII(int[] stones)
    {
        int sum = 0;
        for(int i=0; i<stones.length; i++){
            sum += stones[i];
        }
        int target = sum / 2;
        int dp[][] = new int[stones.length+1][target+1];
        for(int t=0; t<target+1; t++){
            dp[stones.length][t] = 0;
        }
        for(int ind=stones.length-1; ind>=0; ind--){
            for(int t=0; t<target+1; t++){
                int notTake = dp[ind+1][t];
                int take = 0;
                if(stones[ind] <= t)
                    take = stones[ind] + dp[ind+1][t - stones[ind]];
                dp[ind][t] = Math.max(notTake, take);
            }
        }
        return sum - 2 * dp[0][target];
    }
}