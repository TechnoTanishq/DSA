class Pair{
    int row ;
    int col ;
    int time ;

    public Pair(int r , int c , int t ){
        this.row = r ;
        this.col = c ;
        this.time = t;
    }
}

class Solution {

    int n ;
    int m ; 

    int[] delrow = {-1 , 0 , 1 , 0};
    int[] delcol = {0 , 1 , 0 , -1};

    public int orangesRotting(int[][] grid) {
        n = grid.length;
        m = grid[0].length;
        int ogFreshCount = 0 ;
        
        Queue<Pair> q = new LinkedList<>();

        for(int i = 0 ; i < n ; i++){
            for(int j = 0 ; j < m ; j++){
                if(grid[i][j] == 2){
                    q.offer(new Pair(i , j , 0));
                }
                else if(grid[i][j] == 1){
                    ogFreshCount += 1;
                }
            }
        }

        if(ogFreshCount == 0 )return 0;

        int time = 0 ;
        int freshCount = 0 ;

        while(!q.isEmpty()){
            Pair cur = q.poll();
            int row = cur.row ;
            int col = cur.col ;
            int t = cur.time;
            time = Math.max(time , t );

            //check the neighbors 4-directionally
            for(int i = 0 ; i < 4 ; i++){
                int nrow = row + delrow[i];
                int ncol = col + delcol[i];

                if(nrow >= 0 && nrow < n && ncol >=0 && ncol < m &&
                   grid[nrow][ncol] == 1 ){
                    grid[nrow][ncol] = 2;
                    freshCount++;
                    q.offer(new Pair(nrow , ncol , time+1));
                }
            }
        }

        if(freshCount == ogFreshCount){
            return time;
        }
        return -1;
    }
}