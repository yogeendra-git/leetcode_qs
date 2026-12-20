class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int sum=0;
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                if((j-i+1)%2!=0){
                    int subsum=0;
                    for(int k=i;k<=j;k++){
                        subsum+=arr[k];
                    }
                    sum+=subsum;
                }
            }
        }return sum;
    }
}