class Solution {
    public boolean isValid(int i, int j, int n, int m)
    {
        if(i >= 0 && i < n && j >= 0 && j < m)
            return true;
        return false;
    }
    public void dfs(int row, int col, char grid[][], int n, int m, int vis[][])
    {
        vis[row][col] = 1;
        int rowList[] = {-1, 0, 1, 0};
        int colList[] = {0, 1, 0, -1};
        for(int i=0; i<4; i++){
            int nr = row + rowList[i];
            int nc = col + colList[i];
            if(isValid(nr, nc, n, m) && grid[nr][nc] == '1' && vis[nr][nc] == 0)
                dfs(nr, nc, grid, n, m, vis);
        }
    }
    public int numIslands(char[][] grid)
    {
        int vis[][] = new int[grid.length][grid[0].length];
        int a = 0;
        for(int i=0; i<grid.length; i++){
            for(int j=0; j<grid[0].length; j++){
                if(grid[i][j] == '1' && vis[i][j] == 0){
                    dfs(i, j, grid, grid.length, grid[0].length, vis);
                    a++;
                }
            }
        }
        return a;
    }
}