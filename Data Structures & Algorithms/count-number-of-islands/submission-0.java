class Solution {
    public void dfs(char[][] grid, int i, int j){
        if(grid[i][j] == '1'){
            int n = grid.length;
            int m = grid[0].length;
            grid[i][j] = 'x';
            if(j < m - 1) dfs(grid, i, j+1);
            if(j > 0) dfs(grid, i, j-1);
            if(i < n - 1) dfs(grid, i+1, j);
            if(i > 0) dfs(grid, i-1, j);
        }
        
    }

    public int numIslands(char[][] grid) {
        int count = 0;
        int n = grid.length;
        int m = grid[0].length;
        for(int i = 0; i < n; i++){
            for(int j = 0; j < m; j++){
                if(grid[i][j] == '1') {
                    dfs(grid, i, j);
                    count++;
                }
            }
        }
        return count;
    }
}
