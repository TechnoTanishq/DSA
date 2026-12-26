class Solution {
    public void reverse(int start , int end , StringBuilder sb){
        while(start < end ){
            char temp = sb.charAt(start);
            sb.setCharAt(start , sb.charAt(end));
            sb.setCharAt(end , temp);
            start++ ;
            end--;
        }
    }
    public String finalString(String s) {
        int n = s.length();
        int lastI = 0;
        StringBuilder sb = new StringBuilder();

        for(int i = 0 ; i < n ; i++){
            if(s.charAt(i) == 'i'){
                reverse(0 , sb.length()-1 , sb);
               // lastI = i;
            }
            else{
                sb.append(s.charAt(i));
            }
        }

        return sb.toString();
    }
}