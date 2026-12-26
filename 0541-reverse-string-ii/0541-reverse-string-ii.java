class Solution {
    public void reverse(StringBuilder sb , int start , int end ){
        while(start < end ){
            char temp = sb.charAt(start);
            sb.setCharAt(start , sb.charAt(end));
            sb.setCharAt(end , temp);
            start++;
            end--;
        }
    }
    public String reverseStr(String s, int k) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(s);

        for(int i = 0 ; i < n ; i= i+(2*k)){
            reverse(sb , i , Math.min(i+k-1 , n-1));
        }

        return sb.toString();
    }
}