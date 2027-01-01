class Solution {
    public boolean canAliceWin(int[] nums) {
       
        int single=0;
        int doub=0;
        for(int i:nums){
            if(i>=0 && i<=9){
                single+=i;
                
            }
            else if(i>=10 && i<=99){
                doub+=i;
            }
        }
        return single!=doub;
        
    }
}