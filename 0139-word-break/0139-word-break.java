
class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {

        int n = s.length();

        Set<String> set = new HashSet<>(wordDict);

        boolean[] dp = new boolean[n + 1];

        dp[0] = true;

        for (int i = 0; i < n; i++) {

            if (!dp[i]) continue;

            for (int j = i + 1; j <= n; j++) {

                String word = s.substring(i, j);

                if (set.contains(word)) {
                    dp[j] = true;
                }
            }
        }

        return dp[n];
    }
}
