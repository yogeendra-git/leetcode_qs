class Solution {
    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int move=0;
        int median=nums[nums.length/2];
        for(int i:nums){
            move+=Math.abs(i-median);
        }
        return move;
        
    }
}