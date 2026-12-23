class Solution {
    public int orangesRotting(int[][] grid) {

        int ROWS = grid.length;
        int COLS = grid[0].length;

        int fresh = 0;
        int time = 0;
        Queue<int[]> queue = new ArrayDeque<>();

        for(int i = 0; i<ROWS; i++){
            for(int j = 0; j<COLS; j++){
                if(grid[i][j] == 2){
                    queue.offer(new int[]{i, j});
                } 

                if(grid[i][j] == 1){
                    fresh++;
                }
            }
        }

        int[][] directions = {{1,0}, {-1,0}, {0,1}, {0,-1}};
        while(fresh != 0 && !queue.isEmpty()){
            int size = queue.size();
            for(int i = 0; i<size; i++){
                int[] rotOrange = queue.poll();
                int r = rotOrange[0];
                int c = rotOrange[1];
                
                for(int[] dir: directions){
                    int tempR = r + dir[0];
                    int tempC = c - dir[1];

                    if(tempR<0 || tempC<0 || tempR>=ROWS || tempC>=COLS || grid[tempR][tempC]!=1){
                        continue;
                    }

                    fresh--;
                    grid[tempR][tempC] = 2;
                    queue.offer(new int[]{tempR, tempC});
                }
            }

            time++;
        }

        return (fresh == 0)?time:-1;
    }
}