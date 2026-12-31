class Solution {
    public boolean isVowel(char ch ){
        return ch=='a'|| ch=='e'|| ch=='i' || ch=='o'|| ch=='u';
    }
    public int maxVowels(String s, int k) {
        int n = s.length();
        int max = 0 ;
        int count = 0 ;

        
        for(int i = 0 ; i < k ; i++){
            if(isVowel(s.charAt(i))){
                count++;
            }
        }

        max = count;
        int i = 0 ;
        int j = k ;

        while( j < n ){
            if(isVowel(s.charAt(i))){
                count--;
            }
            i++;
            if(isVowel(s.charAt(j))){
                count++;
            }

            max = Math.max(max , count);
            j++;
        }

        return max;
    }
}