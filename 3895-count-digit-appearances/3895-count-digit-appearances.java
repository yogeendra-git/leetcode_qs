class Solution {
    public int countDigitOccurrences(int[] nums, int digit) {
        int count=0;
        for(int num:nums){
            while(num>0){
                int ld=num%10;
                if(ld==digit){
                    count++;
                }num/=10;

            }
        }return count;
    }
}