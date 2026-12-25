class Solution {
    public boolean isValid(int i, int j, int n, int m)
    {
        if(i >= 0 && i < n && j >= 0 && j < m)
            return true;
        return false;
    }
    public void dfs(int row, int col, int n, int m, int image[][], int color)
    {
        int rowList[] = {-1, 0, 1, 0};
        int colList[] = {0, 1, 0, -1};
        int c = image[row][col];
        image[row][col] = color;
        for(int i=0; i<4; i++){
            int nr = row + rowList[i];
            int nc = col + colList[i];
            if(isValid(nr, nc, n, m) && image[nr][nc] == c)
                dfs(nr, nc, n, m, image, color);
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color)
    {
        if(image[sr][sc] == color)
            return image;
        dfs(sr, sc, image.length, image[0].length, image, color);
        return image;
    }
}