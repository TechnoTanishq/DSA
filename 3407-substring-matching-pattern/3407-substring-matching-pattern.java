class Solution {
    public boolean solve(int i , int j , String s , String p ){
        if(j == p.length()){
            return true;
        }

        if(i == s.length()){
            if (p.charAt(j) == '*') {
            return solve(i, j + 1, s, p);
        }
        return false;
        }

        if(p.charAt(j) == '*'){
            return solve(i+1 , j , s , p ) || solve(i , j+1 , s , p);
        }

        if(s.charAt(i) == p.charAt(j)){
            return solve(i+1 , j+1 , s , p);
        }

        return false;

    }
    public boolean hasMatch(String s, String p) {
        int n = s.length();
        for(int i = 0 ; i < n ; i++){
            if(solve(i , 0 , s , p )){
                return true;
            }
        }
        return false;
    }
}