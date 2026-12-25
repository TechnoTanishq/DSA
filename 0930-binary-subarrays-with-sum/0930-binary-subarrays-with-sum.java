class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        int ans = getCount(nums , goal) - getCount(nums , goal - 1);
        return ans ;
    }

    public int getCount(int[] nums , int goal ){
        int left = 0 ;
        int right = 0 ;
        int n = nums.length;
        int count = 0 ;
        int sum = 0 ;

        while(right < n){
            if (goal < 0) return 0;
            sum += nums[right];
            while(left < n && sum > goal){
                sum = sum - nums[left];
                left++;
            }
            count += (right - left + 1);
            right++;
        }

        return count ;

    }
}