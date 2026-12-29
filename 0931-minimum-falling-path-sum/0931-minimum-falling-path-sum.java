class Solution {

    public int minFallingPathSum(int[][] matrix) {

        int n = matrix.length;
        int m = matrix[0].length;

        int mini = Integer.MAX_VALUE;

        int[][] dp = new int[n][m];

        // Base case: first row
        for(int j = 0; j < m; j++){
            dp[0][j] = matrix[0][j];
        }

        // Tabulation
        for(int i = 1; i < n; i++){

            for(int j = 0; j < m; j++){

                int topLeft = (int)1e9;
                int top = (int)1e9;
                int topRight = (int)1e9;

                if(j-1 >= 0){
                    topLeft = dp[i-1][j-1];
                }

                top = dp[i-1][j];

                if(j+1 < m){
                    topRight = dp[i-1][j+1];
                }

                dp[i][j] = matrix[i][j] +
                           Math.min(top, Math.min(topLeft, topRight));
            }
        }

        // Find minimum in last row
        for(int j = 0; j < m; j++){
            mini = Math.min(mini, dp[n-1][j]);
        }

        return mini;
    }
}