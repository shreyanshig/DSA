class Solution {
    public int longestCommonSubsequence(String text1, String text2)
    {
        int prev[] = new int[text2.length()+1];
        for(int ind1=text1.length()-1; ind1>=0; ind1--){
            int current[] = new int[text2.length()+1];
            for(int ind2=text2.length()-1; ind2>=0; ind2--){
                int notTake1 = prev[ind2];
                int notTake2 = current[ind2+1];
                int take = 0;
                if(text1.charAt(ind1) == text2.charAt(ind2))
                    take = 1 + prev[ind2+1];
                current[ind2] = Math.max(Math.max(notTake1, notTake2), take);
            }
            prev = current;
        }
        return prev[0];
    }
}