class Solution {
    public int secondHighest(String s) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int n = s.length();

        for(int i = 0 ; i < n ; i++){
            char ch = s.charAt(i);
            if(Character.isDigit(ch)){
                int digit = ch-'0';
                if(digit > max1){
                    max2 = max1;
                    max1 = digit;
                }
                else if(digit != max1 && digit > max2){
                    max2 = digit;
                }
            }
        }

        if(max2 == Integer.MIN_VALUE){
            return -1;
        }

        if(max1 == max2)return -1;

        return max2;
    }
}