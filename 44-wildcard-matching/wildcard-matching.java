class Solution {
    public boolean isMatch(String s, String p)
    {
        int n = s.length();
        int m = p.length();
        int prev[] = new int[m+1];
        prev[m] = 1;
        for(int j=m-1; j>=0; j--){
            if(p.charAt(j) == '*')
                prev[j] = prev[j+1];
            else
                prev[j] = 0;
        }
        for(int i=n-1; i>=0; i--){
            int current[] = new int[m+1];
            for(int j=m-1; j>=0; j--){
                if(s.charAt(i) == p.charAt(j) || p.charAt(j) == '?')
                    current[j] = prev[j+1];
                else if(p.charAt(j) == '*'){
                    int takeEmpty = current[j+1];
                    int take = prev[j];
                    if(takeEmpty == 1 || take == 1)
                        current[j] = 1;
                    else
                        current[j] = 0;
                }
                else
                    current[j] = 0;
            }
            prev = current;
        }
        if(prev[0] == 1)
            return true;
        return false;
    }
}