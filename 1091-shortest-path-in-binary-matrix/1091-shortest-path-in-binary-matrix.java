class Pair{

    int row;
    int col;
    int len;

    public Pair(int r , int c , int l ){
        this.row = r ;
        this.col = c ; 
        this.len = l ;
    }
}

class Solution {

    int[] delrow = {-1 , -1 , -1 , 0 , 0 , 1 , 1 , 1 };
    int[] delcol = {-1 , 0 , 1 , -1 , 1 , -1 , 0 , 1 };

    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;

        if(grid[0][0] == 1 || grid[n-1][n-1] == 1)return -1;

        Queue<Pair> q = new LinkedList<>();
        grid[0][0] = 1;

        //putting the source in the queue
        q.offer(new Pair(0,0,1));

        while(!q.isEmpty()){
            Pair cur = q.poll();
            int row = cur.row;
            int col = cur.col;
            int len = cur.len;
            if(row == n-1 && col == n-1)return len;

            //eight directional move 
            for(int i = 0 ; i < 8 ; i++){
                int nrow = row + delrow[i];
                int ncol = col + delcol[i];

                if(nrow >=0 && nrow < n && ncol >= 0 && ncol < n && grid[nrow][ncol]==0){
                    grid[nrow][ncol] = 1;
                    q.offer(new Pair(nrow , ncol , len+1));
                }
            }
        }

        return -1;


    }
}