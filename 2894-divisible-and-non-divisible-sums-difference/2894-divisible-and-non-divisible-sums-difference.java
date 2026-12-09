class Solution {
    public int differenceOfSums(int n, int m) {
        int msum=0;
        int rem=0;
        for(int i=1;i<=n;i++){
            
            if(i%m==0){
                msum+=i;
            }
            else rem+=i;
        }return rem-msum;
    }
}