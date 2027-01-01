class Solution {
    public int numSubarraysWithSum(int[] nums, int goal) {
        return solve(nums, goal ) - solve(nums,goal -1 );
    }

    public int solve(int[] nums , int goal){
        if(goal < 0)return 0;
        
        int n = nums.length;
        int low = 0 ;
        int high = 0 ;
        int sum = 0 ;
        int count = 0 ;

        while(high < n){
            sum += nums[high];
           
            while(low <= high && sum > goal){
                sum -= nums[low];
                low++;
            }
            count = count + (high-low + 1);
            high++;
        }

        return count;
    }
}