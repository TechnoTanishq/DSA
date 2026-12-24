class Solution {
    public String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        String start = strs[0];
        String end = strs[strs.length-1];
        int index = 0 ;
        while(index < start.length() && index<end.length()){
            if(start.charAt(index)!=end.charAt(index)){
                break;
            }
            else{
                index++;
            }
        }
        return start.substring(0,index);
    }
}