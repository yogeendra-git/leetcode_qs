class Solution {
    public int findPoisonedDuration(int[] timeSeries, int duration) {
        int n=timeSeries.length;
        int total=0;
        for(int i=0;i<n-1;i++){
            int diff=timeSeries[i+1]-timeSeries[i];
            total+=Math.min(diff,duration);
        }
        if(n>0){
            total+=duration;
        }return total;
    }
}