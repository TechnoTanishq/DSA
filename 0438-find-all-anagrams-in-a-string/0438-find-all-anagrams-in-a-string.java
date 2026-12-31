class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        int n = s.length();
        int m = p.length();

        List<Integer> ans = new ArrayList<>();
        if(m > n)return ans;

        int[] pHash = new int[26];
        int[] sHash = new int[26];

        for(int i = 0 ; i < m ; i++){
            char ch = p.charAt(i);
            pHash[ch-'a']++;
        }

        for(int k = 0 ; k < m ; k++){
            char ch = s.charAt(k);
            sHash[ch-'a']++;
        }

        if(Arrays.equals(pHash , sHash)){
            ans.add(0);
        }

        int i = 0 ;

        for(int j = m ; j < n ; j++){
            char ch = s.charAt(i);
            sHash[ch-'a']--;
            i++;

            ch = s.charAt(j);
            sHash[ch-'a']++;

            if(Arrays.equals(pHash , sHash)){
                ans.add(i);
            }
        }

        return ans;

    }
}