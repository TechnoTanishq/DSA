class Solution {
    public String minRemoveToMakeValid(String s) {
        int n = s.length();
        int count = 0 ;

        StringBuilder sb = new StringBuilder();

        for(char ch : s.toCharArray()){
            if(ch=='('){
                count++;
                sb.append(ch);

            }
            else if(ch==')'){
                if(count>0){
                    sb.append(ch);
                    count--;
                }
            }
            else{
                sb.append(ch);
            }
        }

        //removing the extra counts 
        

       for (int i = sb.length() - 1; i >= 0 && count > 0; i--) {
            if (sb.charAt(i) == '(') {
                sb.deleteCharAt(i);
                count--;
            }
        }

        return sb.toString();
    }
}