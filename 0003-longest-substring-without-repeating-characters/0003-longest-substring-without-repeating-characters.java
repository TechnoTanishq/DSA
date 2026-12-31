class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n = s.length();
        int start = 0 ;
        int maxi = 0 ;
        HashSet<Character> set = new HashSet<>();

        for(int end = 0 ; end < n ; end++){
            char ch = s.charAt(end);

            while(set.contains(ch)){
                set.remove(s.charAt(start));
                start++;
            }

            set.add(ch);
            maxi = Math.max(maxi , end - start + 1 );
        }

        return maxi ;
    }
}