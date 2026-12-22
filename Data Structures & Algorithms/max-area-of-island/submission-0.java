class Solution {

    private int[][] directions = {{1, 0}, {-1, 0},
                                  {0, 1}, {0, -1}};

    public int maxAreaOfIsland(int[][] grid) {
        int ROWS = grid.length;
        int COLS = grid[0].length;
        int[] area = {0,0};

        for(int r = 0; r<ROWS; r++){
            for(int c = 0; c<COLS; c++){
                if(grid[r][c]==1){
                    dfs(grid, r, c, area);
                    area[1] = Math.max(area[1], area[0]);
                    area[0] = 0;
                }
            }
        }

        return area[1];
    }

    public void dfs(int[][] grid, int r, int c, int[] area){
        if(r<0 || c<0 || r>=grid.length || c>=grid[0].length || grid[r][c] == 0){
            return;
        }
        
        area[0] += 1;
        grid[r][c] = 0;
        for(int[] dir:directions){
            dfs(grid, r+dir[0], c+dir[1], area);
        }
    }
}