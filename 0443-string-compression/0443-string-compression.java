class Solution {
    public int compress(char[] chars) {
        int n = chars.length;
        StringBuilder sb = new StringBuilder();

        int idx = 0 ;
        int i = 0 ;
        int j =  0;

        while(i < n && j < n){
            while(j < n && chars[j] == chars[i]){
                j++;
            }
            int len = j-i;
            if(len > 1){
                sb.append(chars[i]);
                sb.append(len);
            }
            else{
                sb.append(chars[i]);
            }


            i=j;
        }


        //sb to input array
        for(int k = 0 ; k < sb.length() ; k++){
            chars[k] = sb.charAt(k);
        }

        return sb.length();
    }
}