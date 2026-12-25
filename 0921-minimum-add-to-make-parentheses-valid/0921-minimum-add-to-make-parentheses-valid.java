class Solution {
    public int minAddToMakeValid(String s) {
        int count = 0 ;
        int cur = 0;

        for(char ch : s.toCharArray()){
            if(ch=='('){
                cur++;
            }
            else{
                cur--;

                if(cur < 0){
                    cur++;
                    count++;
                }
            }
        }

        return cur + count;
    }
}