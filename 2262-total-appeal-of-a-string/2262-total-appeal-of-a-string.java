class Solution {
    public long appealSum(String s) {
        int n = s.length();
        int[] lastSeen = new int[26];
        long ans = 0 ;
        Arrays.fill(lastSeen , -1);

        for(int i = 0 ; i < n ; i++){
            char ch = s.charAt(i);
            int prev = lastSeen[ch-'a'];
            long contribution = (long)(i-prev)*(n-i);
            ans+= contribution;

            lastSeen[ch-'a'] = i;

        }

        return ans ;
    }
}