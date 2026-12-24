class Solution {
    public List<String> removeAnagrams(String[] words) {
        int n = words.length;
        List<String> ans = new ArrayList<>();
        for(String s : words){
            ans.add(s);
        }

        for(int i = 1 ; i < ans.size() ; i++){
            char[] prev = ans.get(i-1).toCharArray();
            Arrays.sort(prev);
            String prevStr = new String(prev);

            char[] cur = ans.get(i).toCharArray();
            Arrays.sort(cur);
            String curStr = new String(cur);

            if(curStr.equals(prevStr)){
                //drop the cur string 
                ans.remove(i);
                i=i-1;
            }
        }

        return ans ;
    }
}