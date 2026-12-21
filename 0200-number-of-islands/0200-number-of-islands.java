class Solution {
    int[] delrow = {-1 , 0 , 1 , 0};
    int[] delcol = {0 , 1 , 0  , -1};
    int n ;
    int m ;

    public void dfs(int row , int col , boolean[][] visited , char[][] grid ){
        visited[row][col] = true;

        // 4 direction move 

        for(int i = 0 ; i < 4 ; i++ ){
            int nrow = row + delrow[i];
            int ncol = col + delcol[i];

            if(nrow >=0 && nrow < n &&
             ncol >= 0 && ncol < m &&
              grid[nrow][ncol] == '1' &&
              visited[nrow][ncol] == false ){
                dfs(nrow , ncol , visited , grid);
              }
        }

    }
    public int numIslands(char[][] grid) {
         n = grid.length;
         m = grid[0].length ;
        int count = 0 ;

        boolean[][] visited = new boolean[n][m];
        //by default false 


        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(grid[i][j] == '1' && visited[i][j] == false){
                    dfs(i , j , visited , grid);
                    count++ ;
                }
            }
        }

        return count ;
    }
}