class Solution {
    public int differenceOfSum(int[] nums) {
        int esum=0;
        int dsum=0;
        for(int i:nums){
            esum+=i;
        }
        for(int i:nums){
            while(i>0){
                int d=i%10;
                dsum+=d;
                i=i/10;
            }
        }return Math.abs(esum-dsum);
    }
}