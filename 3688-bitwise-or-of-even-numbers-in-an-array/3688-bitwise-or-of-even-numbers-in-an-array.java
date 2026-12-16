class Solution {
    public int evenNumberBitwiseORs(int[] nums) {
        int sum=0;
        for(int i:nums){
            if(i%2==0){
                sum |=i;
            }
        }return sum;
    }
}