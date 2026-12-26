class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ans = new ArrayList<>();

        for(int num : bulbs){
            if(ans.contains(num)){
                int index = ans.indexOf(num);
                ans.remove(index);
            }
            else{
                ans.add(num);
            }
        }

        Collections.sort(ans);
        return ans ;
    }
}