class Solution {
    public int bfs(int[][] grid, int i, int j){
        int count = 1;
        int[][] dirs = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        Queue<int[]> queue = new ArrayDeque<>();
        grid[i][j] = 0;
        queue.offer(new int[]{i, j});
        while(!queue.isEmpty()){
            int[] cell = queue.poll();
            for(int[] d : dirs){
                int r = cell[0] + d[0], c = cell[1] + d[1];
                if(r < 0 || c < 0 || r == grid.length || c == grid[0].length || grid[r][c] == 0) continue;
                grid[r][c] = 0;
                queue.offer(new int[]{r, c});
                count++;
            }
        }
        return count;
    }

    public int maxAreaOfIsland(int[][] grid) {
        int maxArea = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1){
                    int area = bfs(grid, i, j);
                    if(area > maxArea) maxArea = area;
                }
            }
        }
        return maxArea;
    }
}
