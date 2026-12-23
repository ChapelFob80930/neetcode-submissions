class Solution {

    private int[][] directions = {{1, 0}, {-1, 0},
                                  {0, 1}, {0, -1}};

    

    public List<List<Integer>> pacificAtlantic(int[][] heights) {

        int ROWS = heights.length;
        int COLS = heights[0].length;

        List<List<Integer>> res = new ArrayList<>();

        boolean[][] pac = new boolean[ROWS][COLS];
        boolean[][] atl = new boolean[ROWS][COLS];

        for(int r = 0; r<ROWS; r++){
            dfs(heights, r, 0, pac);
            dfs(heights, r, COLS-1, atl);
        }

        for(int c = 0; c<COLS; c++){
            dfs(heights, 0, c, pac);
            dfs(heights, ROWS-1, c, atl);
        }

        for(int r = 0; r<ROWS; r++){
            for(int c = 0; c<COLS; c++){
                if(pac[r][c] && atl[r][c]){
                    res.add(Arrays.asList(r, c));
                }
            }
        }

        return res;
    }

    public void dfs(int[][] height, int r, int c, boolean[][] oceans){
        oceans[r][c] = true;
        for(int[] dir: directions){
            int row = r+dir[0];
            int col = c+dir[1];

            if(row<0 || col<0 || row>=height.length || col>=height[0].length || height[r][c]>height[row][col] || oceans[row][col]){
                continue;
            }
            
            dfs(height, row, col, oceans);
        }
    }
}