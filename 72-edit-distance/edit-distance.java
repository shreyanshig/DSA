class Solution {
    public int minDistance(String word1, String word2)
    {
        int n = word1.length();
        int m = word2.length();
        int prev[] = new int[m+1];
        for(int ind2=0; ind2<m; ind2++){
            prev[ind2] = m - ind2;
        }
        for(int ind1=n-1; ind1>=0; ind1--){
            int current[] = new int[m+1];
            current[m] = n - ind1;
            for(int ind2=m-1; ind2>=0; ind2--){
                if(word1.charAt(ind1) == word2.charAt(ind2))
                    current[ind2] = prev[ind2+1];
                else{
                    int insert = 1 + current[ind2+1];
                    int delete = 1 + prev[ind2];
                    int replace = 1 + prev[ind2+1];
                    current[ind2] = Math.min(insert, Math.min(delete, replace));
                }
            }
            prev = current;
        }
        return prev[0];
    }
}