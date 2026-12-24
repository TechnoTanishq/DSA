class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        int n = strs.length;
        if(n==0)return "";

        String first = strs[0];
        String last = strs[n-1];

        int i = 0 ;

        if(first == null)return "";
        
        while(i < first.length() && i < last.length()){
            if(first.charAt(i) != last.charAt(i)){
                break;
            }
            else{
                i++;
            }
        }

        if(i==0){
            return "";
        }

        return last.substring(0,i);
    }
}