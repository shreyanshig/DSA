class Solution {
    public int longestPalindromeSubseq(String s)
    {
        int prev[] = new int[s.length()+1];
        for(int ind1=s.length()-1; ind1>=0; ind1--){
            int current[] = new int[s.length()+1];
            for(int ind2=1; ind2<s.length()+1; ind2++){
                int notTake1 = prev[ind2];
                int notTake2 = current[ind2-1];
                int take = 0;
                if(s.charAt(ind1) == s.charAt(ind2-1))
                    take = 1 + prev[ind2-1];
                current[ind2] = Math.max(take, Math.max(notTake1, notTake2));
            }
            prev = current;
        }
        return prev[s.length()];
    }
}