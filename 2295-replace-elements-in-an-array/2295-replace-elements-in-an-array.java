class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;

        HashMap<Integer,Integer> map = new HashMap<>();

        //put all numbers in the map 
        for(int index = 0 ; index < n ; index ++){
            map.put(nums[index] , index);
        }

        //eg. nums = [ 1,2,4,6]
        //map => 1->0 , 2->1, 4->2  , 6->3  

        //perform the operations 
        for(int[] op : operations){
            int getN = op[0];
            int changeN = op[1];

            //get the index of the getN 
            int index = map.get(getN);
            nums[index] = changeN;
            map.put(changeN , index);
            map.remove(getN);
        }

        return nums;
    }
}