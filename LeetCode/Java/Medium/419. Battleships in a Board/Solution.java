class Solution {
    void dfs(char[][] grid, int i,int j){
        int m = grid.length;
        int n = grid[0].length;

        if(i < 0 || j<0 || i>=m || j>=n || grid[i][j] == '.'){
            return;
        }

        grid[i][j] = '.';
        dfs(grid,i+1,j);
        dfs(grid,i-1,j);
        dfs(grid,i,j+1);
        dfs(grid,i,j-1);
    }
    public int countBattleships(char[][] board) {
        int count = 0;
        int m = board.length;
        int n = board[0].length;

        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(board[i][j] == 'X'){
                    count++;
                    dfs(board,i,j);
                }
            }
        }
        return count;
    }
}