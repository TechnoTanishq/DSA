class Solution {
    public long subArrayRanges(int[] nums) {

        int n = nums.length;
        int largest = 0, smallest = 0;
        long res = 0;

        for (int i = 0; i < n; i++) {
            largest = nums[i];
            smallest = nums[i];

            for (int j = i + 1; j < n; j++) {
                largest = Math.max(largest, nums[j]);
                smallest = Math.min(smallest, nums[j]);
                res += (largest - smallest);
            }
        }
        return res;
    }
}
