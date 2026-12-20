class Solution {

    public int ROWS, COLS;

    public boolean exist(char[][] board, String word) {
        ROWS = board.length;
        COLS = board[0].length;

        for(int r = 0; r<ROWS; r++){
            for(int c = 0; c<COLS; c++){
                if(backtracking_dfs(board, word, r, c, 0)){
                    return true;
                }
            }
        }

        return false;
    }

    public boolean backtracking_dfs(char[][] board, String word, int r, int c, int i) {
        if(i == word.length()){
            return true;
        }

        if(r<0 || c<0 || r>=ROWS || c>=COLS || board[r][c]!=word.charAt(i) || word.charAt(i)=='#'){
            return false;
        }

        board[r][c] = '#';

        boolean res = backtracking_dfs(board, word, r+1, c, i+1) || 
                        backtracking_dfs(board, word, r, c+1, i+1) ||
                        backtracking_dfs(board, word, r-1, c, i+1) ||
                        backtracking_dfs(board, word, r, c-1, i+1);

        board[r][c] = word.charAt(i);
        
        return res;

    }
}