class Solution {
    public int solve(int i , int n ,int[][] dp ,  List<Integer> list){
        if(i==0){
            if(n % list.get(i) == 0 ){
                return n/list.get(i);
            }
            return (int)1e9 ;
        }

        if(dp[i][n] != -1)return dp[i][n];

        int take = (int)1e9 ;
        if(list.get(i) <= n){
            take = 1 + solve(i , n-list.get(i) , dp,  list); 
        }

        int notTake = 0 + solve(i-1 , n ,dp , list);

        return dp[i][n] = Math.min(take , notTake);
    }
    public int numSquares(int n) {
        List<Integer> list = new ArrayList<>();
        for(int i = 1 ; i*i <= n ; i++){
            list.add(i*i);
        }
        int[][] dp = new int[list.size()][n+1];
        for(int[] ar : dp ){
            Arrays.fill(ar , -1 );
        }

        return solve(list.size()-1 , n , dp , list );
    }
}

// class Solution {
//     public int numSquares(int n) {

//         int[] dp = new int[n + 1];

//         //Worst case: n = 1 + 1 + 1 + ... + 1
//         Arrays.fill(dp, n + 1);

//         dp[0] = 0;

//         for (int i = 1; i <= n; i++) {

//             for (int j = 1; j * j <= i; j++) {

//                 int square = j * j;

//                 dp[i] = Math.min(
//                     dp[i],
//                     dp[i - square] + 1
//                 );
//             }
//         }

//         return dp[n];
//     }
// }