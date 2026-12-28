class Solution {
    public int solve(int i , int n , String s , int[] dp){
        if(i==n)return 1;
        if(s.charAt(i) == '0'){
            return 0;
        }

        if(dp[i] != -1 )return dp[i];

        int count = 0;
        count = solve(i+1 , n , s , dp);

        if(i+1 < n){
            int twoDigit = Integer.parseInt(s.substring(i , i+2));
            if(twoDigit >= 10 && twoDigit <= 26){
                count += solve(i+2 , n , s , dp );
            }
        }

        return dp[i] = count ;
    }
    public int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n];
        Arrays.fill(dp , -1);

        return solve(0, n , s , dp);
    }
}