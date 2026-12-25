class Solution {
    public int maxCoins(int[] nums)
    {
        int arr[] = new int[nums.length+2];
        arr[0] = 1;
        arr[arr.length-1] = 1;
        for(int i=1; i<arr.length-1; i++){
            arr[i] = nums[i-1];
        }
        int n = arr.length;
        int dp[][] = new int[n+1][n+1];
        for(int i=n-1; i>=1; i--){
            for(int j=1; j<n-1; j++){
                if(i > j)
                    continue;
                int max = (int)-1e9;
                for(int ind=i; ind<j+1; ind++){
                    int a = (arr[i-1] * arr[ind] * arr[j+1]) + dp[i][ind-1] + dp[ind+1][j];
                    max = Math.max(max, a);
                }
                dp[i][j] = max;
            }
        }
        return dp[1][n-2];
    }
}