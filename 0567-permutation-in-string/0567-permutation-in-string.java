class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n = s1.length();    //3
        int m = s2.length();    //4

        if(n > m )return false;

        int[] s1Freq = new int[26];
        int[] windowFreq = new int[26];

        for(int i = 0 ; i < n ; i++){
            char ch = s1.charAt(i);
            s1Freq[ch - 'a']++;
        }

        int i = 0 ;
        int j = i ;

          for(j = i ; j < (i + n) ; j++){
                char ch = s2.charAt(j);
                windowFreq[ch-'a']++;
            }

            if(Arrays.equals(s1Freq,windowFreq)){
                return true;
            }

            for( ; j < m ; j++){
                windowFreq[s2.charAt(i)-'a']--;
                i++;
                windowFreq[s2.charAt(j)-'a']++;

                if(Arrays.equals(s1Freq , windowFreq)){
                    return true;
                }
            }


            return false;

      
    }
}