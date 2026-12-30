class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String , Integer> map = new HashMap<>();
        for(String str : arr){
            map.put(str, map.getOrDefault(str,0)+1);
        }

        for(String str : arr){
            int freq = map.get(str);
            if(freq == 1){
                k--;
                if(k==0){
                    return str;
                }
            }
        }

        return "";
    }
}