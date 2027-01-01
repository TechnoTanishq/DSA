class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        return solve(nums , k) - solve(nums , k-1);
    }
    public int solve(int[] nums , int k){
        // <=k
            if(k < 0)return 0;
        int n = nums.length;
        int low = 0;
        int high = 0;
        int ans = 0;
        HashMap<Integer,Integer> map = new HashMap<>();

        while(high < n){
            //set.add(nums[high]);
            map.put(nums[high] , map.getOrDefault(nums[high] , 0) +1);

            while(low < n && map.size() > k){
                map.put(nums[low] , map.get(nums[low])-1);

                if(map.get(nums[low]) == 0){
                    map.remove(nums[low]);
                }
                low++;
            }

            ans = ans + (high - low + 1);
            high++;
        } 
        return ans ;
    }
}