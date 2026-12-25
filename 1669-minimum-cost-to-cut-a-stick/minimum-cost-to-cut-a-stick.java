class Solution {
    public int minCost(int n, int[] cuts)
    {
        int arr[] = new int[cuts.length+2];
        arr[arr.length-1] = n;
        for(int i=1; i<arr.length-1; i++){
            arr[i] = cuts[i-1];
        }
        Arrays.sort(arr);
        int dp[][] = new int[arr.length+1][arr.length+1];
        for(int i=arr.length-2; i>=1; i--){
            for(int j=1; j<=arr.length-2; j++){
                if(i > j)
                    continue;
                int min = (int)1e9;
                for(int ind=i; ind<j+1; ind++){
                    int a = (arr[j+1] - arr[i-1]) + dp[i][ind-1] + dp[ind+1][j];
                    min = Math.min(min, a);
                }
                dp[i][j] = min;
            }
        }
        return dp[1][arr.length-2];
    }
}