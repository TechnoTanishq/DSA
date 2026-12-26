class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean[] hash = new boolean[101];//false initially 
        int n = bulbs.size();
        List<Integer> ans = new ArrayList<>();
        
        for(int i = 0 ; i < n ; i++){

            hash[bulbs.get(i)] = !hash[bulbs.get(i)];
        }
        for(int i = 1 ; i <= 100 ; i++){
            if(hash[i] == true){
                ans.add(i);
            }
        }

        Collections.sort(ans);
        return ans ;
    }
}