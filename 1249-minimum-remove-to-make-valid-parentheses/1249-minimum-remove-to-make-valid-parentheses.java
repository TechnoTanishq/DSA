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
        int i = sb.length() - 1;

        while(i >= 0 && count > 0){
           if(sb.charAt(i)=='('){
            sb.deleteCharAt(i);
            count--;
           }
           i--;
        }

        return sb.toString();
    }
}