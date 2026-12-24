class Solution {
    public int lengthOfLongestSubstring(String s) {
        int maxLen = 0;

        int n = s.length();

        for (int i = 0; i < n; i++) {
            HashSet<Character> set = new HashSet<>();
            for (int j = i; j < n; j++) {
                char ch = s.charAt(j);
                if (set.contains(ch)) {
                    break;
                }
                set.add(ch);
                maxLen = Math.max(maxLen, (j - i + 1));
            }
        }
        return maxLen;

        //using sliding window approach 
        // int right = 0 ;
        // int left = 0 ;
        // int maxLen = 0;
        // int curLen = 0 ;
        // int[] hash = new int[256];
        // for(int i =0;i<256;i++){
        //     hash[i]=-1;
        // } 

        // while(right < s.length()){
        //     char ch = s.charAt(right);
        //     if(hash[ch]!=-1 && hash[ch]>=left){
        //         left = hash[ch]+1;
        //     }
        //     hash[ch]=right;
        //     maxLen = Math.max(maxLen,right-left+1);
        //     right=right+1;
        // }
        // return maxLen;
    }
}