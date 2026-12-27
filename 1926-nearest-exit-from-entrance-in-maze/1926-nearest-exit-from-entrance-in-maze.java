class Pair{
    int row ;
    int col ;
    int len ;
    public Pair(int r , int c , int l){
        this.row = r;
        this.col = c ;
        this.len = l;
    }
}

class Solution {
    int n ;
    int m ;

    int[] delRow = {-1 , 0 , 1 , 0};
    int[] delCol = {0 , 1 , 0 , -1};

    public int nearestExit(char[][] maze, int[] entrance) {
         n = maze.length;
         m = maze[0].length;

         int start = entrance[0];
         int end = entrance[1];

         boolean[][] visited = new boolean[n][m];

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(entrance[0],entrance[1],0));
        visited[start][end] = true;

        while(!q.isEmpty()){
            Pair cur = q.poll();
            int row = cur.row;
            int col = cur.col;
            int len = cur.len;

            if((row==0 || row == n-1 || col==0 || col==m-1) && (row!=entrance[0] || col!=entrance[1]) ){
                return len;
            }

            for(int i = 0 ; i < 4 ; i++){
                int nrow = row + delRow[i];
                int ncol = col + delCol[i];

                if(nrow >= 0 && nrow < n &&
                   ncol >= 0 && ncol < m &&
                   maze[nrow][ncol] == '.' && visited[nrow][ncol] == false){
                    visited[nrow][ncol] = true;
                    q.offer(new Pair(nrow , ncol , len + 1 ));
                   }
            }
        }
        return -1 ;
    }
}