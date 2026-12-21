class Solution {
    int[] delrow = {-1 , 0 , 1 , 0};
    int[] delcol = {0 , 1 , 0, -1} ;
    int n ; 
    int m ;

    public int dfs(int row , int col , int[] count , boolean[][] visited , int[][] grid){
        visited[row][col] = true;
        count[0]++;

        // we will check its 4 neighbors 
        for(int i = 0 ; i < 4 ; i++){
            int nrow = row + delrow[i];
            int ncol = col + delcol[i];

            //validity check
            if(nrow >= 0 && nrow < n &&
               ncol >= 0 && ncol < m && 
               visited[nrow][ncol] == false &&
               grid[nrow][ncol] == 1 ){
                    dfs(nrow , ncol , count, visited , grid);
               }
        }

        return count[0];
    }
    public int maxAreaOfIsland(int[][] grid) {
         n = grid.length;
         m = grid[0].length;

        int maxArea = 0 ;

        boolean[][] visited = new boolean[n][m];
        int[] count = new int[1];

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(grid[i][j] == 1 && visited[i][j] == false){
                    //go and visite and calculate 
                    count[0] = 0;
                    int curArea = dfs(i , j , count ,visited , grid);
                    maxArea = Math.max(curArea , maxArea);
                }   
            }
        }

        return maxArea;
    }
}