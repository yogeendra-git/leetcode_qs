class Solution {
    public int alternatingSum(int[] nums) {
        int sum=0;
        int ev=0;
        int odd=0;
        for(int i=0;i<nums.length;i+=2){
            ev+=nums[i];
        }
        for(int i=1;i<nums.length;i+=2){
            odd+=nums[i];
        }
        return sum=ev-odd;
    }
}