class Solution {
    public int longestConsecutive(int[] nums) {
        int n = nums.length;
        if(n==0)return 0;

        HashSet<Integer> set = new HashSet<>();
        int len = 1;
        int maxLen = 1;

        for(int num : nums){
            set.add(num);
        }

        for( int num : set ){
            if(!set.contains(num - 1)){
                //if the prev is not there then this is the only start 
                len=1;
                while(set.contains(num+1)){
                    num=num+1;
                    len++;
                    maxLen = Math.max(len , maxLen);
                }
            }
        }

        return maxLen;
    }
}