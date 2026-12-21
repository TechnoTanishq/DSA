class Solution {

    int n ;
    int m ;
    int[] delrow = {-1 , 0 , 1, 0};
    int[] delcol = {0 , 1 , 0 , -1};

    int ogColor;

    //   dfs(sr , sc , color , image , ans , visited);
    public void dfs(int row , int col , int color , int[][] image ,
    int[][] ans , boolean[][] visited){
        ans[row][col] = color ;
        visited[row][col] = true;

        for(int i = 0 ; i < 4 ; i++){
            int nrow = row + delrow[i];
            int ncol = col + delcol[i];

            if(nrow >= 0 && nrow < n &&
               ncol >= 0 && ncol < m &&
               image[nrow][ncol] == ogColor && visited[nrow][ncol] == false){
                dfs(nrow , ncol , color , image , ans , visited);
               }
        }
    }
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
         n = image.length;
         m = image[0].length;

        int[][] ans = new int[n][m];

         ogColor = image[sr][sc];

        if(ogColor == color)return image;

        boolean[][] visited = new boolean[n][m];

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                ans[i][j] = image[i][j];
            }
        }
        dfs(sr , sc , color , image , ans , visited);

        return ans;
    }
}