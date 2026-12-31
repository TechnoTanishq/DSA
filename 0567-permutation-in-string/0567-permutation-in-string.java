class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();
        int m = s2.length();

        if(n > m )return false;

        int[] hash = new int[26];
        int[] window = new int[26];

        int i = 0 ;

        //mapping the s1 first 
        for(int k = 0 ; k < n ; k++){
            hash[s1.charAt(k) - 'a']++;
        }

        int j = 0 ;

        //mapping the first start window 
        for( j = 0 ; j < n ; j++){
            window[s2.charAt(j)-'a']++;
        }

        if(Arrays.equals(hash , window)){
            return true;
        }

        //check the remaining s2 string 
        for( ; j < m ; j++ ){
            char ch = s2.charAt(i);
            window[ch-'a']--;   
            i++;

             ch = s2.charAt(j);
            window[ch-'a']++;   

            if(Arrays.equals(window , hash)){
                return true;
            }
        }

        return false;
    }
}