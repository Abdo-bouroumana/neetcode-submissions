class Solution {
    public void rottingPropagation(int[][] grid, int[][] minTime, int i, int j, int minutes){
        if(i < 0 || j < 0 || i >= grid.length || j >= grid[0].length || grid[i][j] == 0) return;

        if(minutes < minTime[i][j]) {
            minTime[i][j] = minutes;
            rottingPropagation(grid, minTime, i + 1, j, minutes + 1);
            rottingPropagation(grid, minTime, i - 1, j, minutes + 1);
            rottingPropagation(grid, minTime, i , j + 1, minutes + 1);
            rottingPropagation(grid, minTime, i , j - 1, minutes + 1);
        }


    }

    public int orangesRotting(int[][] grid) {
        int[][] minTime = new int[grid.length][grid[0].length];
        for(int[] arr : minTime){
            Arrays.fill(arr, Integer.MAX_VALUE);
        }

        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 2){
                    rottingPropagation(grid, minTime, i, j, 0);
                }
            }
        }

        int time = 0;
        for(int i = 0; i < grid.length; i++){
            for(int j = 0; j < grid[0].length; j++){
                if(grid[i][j] == 1 && minTime[i][j] == Integer.MAX_VALUE) return -1;
                if(minTime[i][j] > time && minTime[i][j] != Integer.MAX_VALUE) time = minTime[i][j];
            }
        }
        return time;
    }
}
